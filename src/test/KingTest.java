package test;

import main.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KingTest {

    Echiquier ech;
    King king;

    @BeforeEach
    void setUp() {
        ech = new Echiquier();
        king = new King(Piece.WHITE); // roi blanc
        ech.pieces[4][4] = king; // e5
    }

    @Test
    void move_one_square_up_ok() {
        assertTrue(king.isMovementValid(4, 4, 4, 5, ech));
    }

    @Test
    void move_one_square_down_ok() {
        assertTrue(king.isMovementValid(4, 4, 4, 3, ech));
    }

    @Test
    void move_one_square_diagonal_ok() {
        assertTrue(king.isMovementValid(4, 4, 5, 5, ech));
    }

    @Test
    void move_two_squares_horizontal_ko() {
        assertFalse(king.isMovementValid(4, 4, 6, 4, ech));
    }

    @Test
    void move_two_squares_vertical_ko() {
        assertFalse(king.isMovementValid(4, 4, 4, 6, ech));
    }

    @Test
    void stay_in_place_ko() {
        assertFalse(king.isMovementValid(4, 4, 4, 4, ech));
    }

    @Test
    void capture_enemy_ok() {
        ech.pieces[5][4] = new Pawn(Piece.BLACK); // pièce noire devant le roi
        assertTrue(king.isMovementValid(4, 4, 4, 5, ech));
    }

    @Test
    void capture_ally_ko() {
        ech.pieces[5][4] = new Pawn(Piece.WHITE); // pièce blanche devant le roi
        assertFalse(king.isMovementValid(4, 4, 4, 5, ech));
    }

    @Test
    void move_off_board_ko() {
        King k = new King(Piece.WHITE);
        ech.pieces[0][0] = k; // a1
        assertFalse(k.isMovementValid(0, 0, -1, 0, ech)); // hors plateau
        assertFalse(k.isMovementValid(0, 0, 0, -1, ech));
    }
}
