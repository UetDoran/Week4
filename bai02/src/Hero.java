class Hero extends ActionCharacter implements CanFight,CanSwim,CanFly{
    public void fly(){System.out.println("Hero is flying");}
    public void swim() {System.out.println("Hero is swimming");}
    public static void main(String[] args){
        Hero hero = new Hero();
        hero.swim();
        hero.fight();
    }
}
