package main;

public class Bishop extends Piece{
    public Bishop(int color) {

        super("bishop",color, "♝", "♗");
    }

  @Override
    public boolean isMovementValid(int startX, int startY, int endX, int endY, Echiquier echiquier) {
        // bornes
        if (endX < 0 || endX >= 8 || endY < 0 || endY >= 8) return false;

        int dx = endX - startX;
        int dy = endY - startY;

        int mul_x = dx > 0 ? 1 : -1;
        int mul_y = dy > 0 ? 1 : -1;

        int check_x = 1;
        int check_y = 1;



        while(check_x < Math.abs(dx)){
                System.out.println("Vérification de la case " + ((check_y*mul_y + startY)+"") + ((check_x*mul_x + startX)+""));
            if(echiquier.pieces[check_y*mul_y + startY][check_x*mul_x + startX] == null){
                check_x++;
                check_y++;
            }
            else{
                System.out.println("C'était pas null");
                return false;
            }
        }



        if(Math.abs(dx) == Math.abs(dy)) return true;
        return false;
    }

    public void deplacementPossible(Echiquier e, int x, int y){
        this.casePossible = new boolean[e.pieces.length][e.pieces[1].length];
        for(int i = 0; i < e.pieces.length; i++){
            for(int j = 0; j < e.pieces[i].length; j++){
                this.casePossible[i][j] = this.isMovementValid(x, y, j, i, e);
            }
        }
    }
}