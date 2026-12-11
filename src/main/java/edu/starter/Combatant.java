package  edu.starter;

abstract public class Combatant {
        private final String name;
        private int maxHP;
        private int hp;
        private int resource;
        private int defensePower;
        private boolean defense;
        private int attackUpgrade;

        protected Combatant(String name, int startingHp, int resource, boolean defense, int defensePower) {
            this.name = name;
            this.maxHP = startingHp;
            this.hp = startingHp;
            this.resource = resource;
            this.defense = defense;
            this.defensePower = defensePower;
        }

        protected abstract int baseAttack();

        public final int attackDamage() {
            return baseAttack() + attackUpgrade;
        }

        int getHP(){
            return this.hp;
        }

        int getDefensePower(){
            return this.defensePower;
        }

        String getName(){
            return this.name;
        }

        void attak(Enemy enemy){
            enemy.takeDamage(attackDamage());
            System.out.println("You attacked the enemy! Enemy HP is now: " + enemy.getHP());
        }
        boolean Special(Enemy enemy){
            if (this.resource >= 3){
                enemy.takeDamage(15);
                this.resource -= 3;
                System.out.println("You used a special attack! Enemy HP is now: " + enemy.getHP());
                return false;
            }
            else {
                System.out.println("Not enough resources to use special attack!");
                return true;
            }
        }
        void setDefense(boolean defense){
            this.defense = defense;
        }
        void takeDamage(int damage){
            this.hp -= damage;
            if (this.hp < 0)
                this.hp = 0;
            System.out.println("The enemy attacked you! Your HP is now: " + this.hp);
        }
        void setmaxHP(int newMaxHP){
            this.maxHP = newMaxHP;
        }
        void heal(int amount){
            this.hp += amount;
            if (this.hp > this.maxHP)
                this.hp = this.maxHP;
            System.out.println("You feel butterflys on your skin, you got healed! Your HP is now: " + this.hp);
        }

        void setPower(int attackUpgrade){
            this.attackUpgrade = attackUpgrade;
            System.out.println("You gained more power!");
        }
        boolean isDefending(){
            return this.defense;
        }
        void recover(){
            this.resource += 3;
            if (this.resource > 10)
                this.resource = 10;
            System.out.println("You recovered resources! Your resources are now: " + this.resource);
        }
        boolean isAlive(){
            return this.hp > 0;
        }

    }