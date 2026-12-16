public class enemy {
    private float health = 100;

    public void takeDamage(){
        if (this.health > 0){
            this.health -= 10;
            System.out.println("Health is " + this.health);
        }else{
            System.out.println("You won!");
        }
    }
}
