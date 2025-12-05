package mudGame;

import java.util.Random;

public class npc {



    private String name;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int level;
    private int expReward;
    private Random random;




    public npc(String name, int level, Random random) {
        this.name = name;
        this.level = level;
        this.random = random;

        // 根据等级计算属性
        this.maxHealth = 50 + (level - 1) * 20;
        this.health = maxHealth;
        this.attack = 10 + (level - 1) * 3;
        this.defense = 5 + (level - 1) * 2;
        this.expReward = 20 + (level - 1) * 10;
    }

    // 普通攻击
    public int normalAttack() {
        int baseDamage = attack;
        int variance = random.nextInt(5) + 1;
        int damage = baseDamage + variance;

        // 10%的暴击几率
        if (random.nextInt(100) < 10) {
            damage = (int)(damage * 1.5);
            System.out.print(name + " 暴击！");
        }

        return damage;
    }

    // 受到伤害
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        health -= actualDamage;
        if (health < 0) health = 0;

        System.out.println(name + " 受到 " + actualDamage + " 点伤害");
    }

    // 检查是否存活
    public boolean isAlive() {
        return health > 0;
    }

    // 显示状态
    public void showStatus() {
        System.out.print(name + " 生命值: " + health + "/" + maxHealth);
    }

    // Getter方法
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getExpReward() { return expReward; }
    public int getLevel() { return level; }








}
