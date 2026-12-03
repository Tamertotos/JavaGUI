public class Squad {
    private String name;
    private Leader leader;
    private Hero[] heroes;
    private int counter = 0;


    public Squad(String name) {
        this.name = name;
        heroes = new Hero[1];
    }

    public void addHero(Hero hero){
        if (counter == 0){
            heroes[counter++] = hero;
        } else {
            throw new TooManyHeroesException("Too many heroes");
        }

    }

    public void setLeader(Leader leader){
        this.leader = leader;
    }

    @Override
    public String toString() {
        return name + ", leader: "
                + leader.getName() + ",heroes: " + heroes[0].getName();
    }
}
