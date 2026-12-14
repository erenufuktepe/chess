package model;

import model.enums.PieceType;
import model.factory.PieceFactory;
import model.pieces.Piece;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private static final PieceType[] BACK_RANK = {
            PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, PieceType.QUEEN,
            PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK
    };
    private static final int SIZE = Position.BOARD_SIZE;

    private final Piece[][] pieces = new Piece[SIZE][SIZE];
    private final AttackDetector attackDetector = new AttackDetector(this);
    private Move lastMove;

    private Board() {
    }

    public static Board empty() {
        return new Board();
    }

    public static Board standard() {
        Board board = new Board();
        for (int column = 0; column < SIZE; column++) {
            board.place(0, column, BACK_RANK[column], false);
            board.place(1, column, PieceType.PAWN, false);
            board.place(6, column, PieceType.PAWN, true);
            board.place(7, column, BACK_RANK[column], true);
        }
        return board;
    }

    private void place(int row, int column, PieceType type, boolean isWhite) {
        setPieceAt(new Position(row, column), PieceFactory.createPiece(type, isWhite));
    }

    public Piece getPieceAt(Position position) {
        return pieces[position.getRow()][position.getColumn()];
    }

    public Board setPieceAt(Position position, Piece piece) {
        pieces[position.getRow()][position.getColumn()] = piece;
        return this;
    }

    public boolean isEmpty(Position position) {
        return getPieceAt(position) == null;
    }

    public Move getLastMove() {
        return this.lastMove;
    }

    public void applyMove(Move move, PieceType promotionType) {
        Position from = move.getFrom();
        Position to = move.getTo();
        Piece piece = getPieceAt(from);
        if (piece == null) {
            throw new IllegalArgumentException("No piece at " + from);
        }

        if (move.isEnPassant()) {
            setPieceAt(new Position(from.getRow(), to.getColumn()), null);
        }
        if (move.isCastling()) {
            moveCastlingRook(from, to);
        }

        Piece landed = move.isPromotion() ? promote(piece, promotionType) : piece;
        setPieceAt(to, landed.setHasMoved(true));
        setPieceAt(from, null);
        lastMove = move;
    }

    private void moveCastlingRook(Position kingFrom, Position kingTo) {
        boolean kingSide = kingTo.getColumn() > kingFrom.getColumn();
        Position rookFrom = new Position(kingFrom.getRow(), kingSide ? SIZE - 1 : 0);
        Position rookTo = new Position(kingFrom.getRow(), (kingFrom.getColumn() + kingTo.getColumn()) / 2);
        setPieceAt(rookTo, getPieceAt(rookFrom).setHasMoved(true));
        setPieceAt(rookFrom, null);
    }

    private Piece promote(Piece pawn, PieceType promotionType) {
        PieceType type = promotionType == null ? PieceType.QUEEN : promotionType;
        if (type == PieceType.KING || type == PieceType.PAWN) {
            throw new IllegalArgumentException("Cannot promote to " + type);
        }
        return PieceFactory.createPiece(type, pawn.isWhite());
    }

    public Board copy() {
        Board copy = new Board();
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                Piece piece = pieces[row][column];
                copy.pieces[row][column] = piece == null ? null : piece.copy();
            }
        }
        copy.lastMove = lastMove;
        return copy;
    }

    public boolean isSquareAttacked(Position position, boolean byWhite) {
        return attackDetector.isAttacked(position, byWhite);
    }

    public boolean isInCheck(boolean white) {
        Position king = findKing(white);
        return king != null && isSquareAttacked(king, !white);
    }

    public List<Move> getLegalMoves(Position from) {
        Piece piece = getPieceAt(from);
        if (piece == null) {
            return List.of();
        }
        return piece.getCandidateMoves(this, from).stream()
                .filter(move -> !leavesKingInCheck(move, piece.isWhite()))
                .toList();
    }

    public boolean hasAnyLegalMove(boolean white) {
        return positionsOf(white).stream().anyMatch(position -> !getLegalMoves(position).isEmpty());
    }

    private boolean leavesKingInCheck(Move move, boolean white) {
        Board after = copy();
        after.applyMove(move, PieceType.QUEEN);
        return after.isInCheck(white);
    }

    private Position findKing(boolean white) {
        return positionsOf(white).stream()
                .filter(position -> getPieceAt(position).getType() == PieceType.KING)
                .findFirst()
                .orElse(null);
    }

    private List<Position> positionsOf(boolean white) {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            for (int column = 0; column < SIZE; column++) {
                Piece piece = pieces[row][column];
                if (piece != null && piece.isWhite() == white) {
                    positions.add(new Position(row, column));
                }
            }
        }
        return positions;
    }
}
