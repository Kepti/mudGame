package mudGame;

import java.util.ArrayList;

import java.util.Random;

public class player {

    private String name;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;

    private int level;
    private int experience;
                                          //等级与经验

    private ArrayList<Skill> skills;




    public player(String name, int maxHealth, int attack, int defense, int level) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = maxHealth;
        this.attack = attack;
        this.defense = defense;
        this.level = level;
        this.experience = 0;
        this.skills = new ArrayList<>();
    }


    public int getExperience() {
        return experience;
    }


    public void setHealth(int health) {
        this.health = Math.min(health, maxHealth);
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public void learnSkill(Skill skill) {
        skills.add(skill);
        System.out.println("学会了技能: " + skill.getName());
    }




    // 显示技能
    public void showSkills() {
        System.out.println("技能列表");
        if (skills.isEmpty()) {
            System.out.println("还没有学会任何技能");
        } else {
            for (int i = 0; i < skills.size(); i++) {
                Skill skill = skills.get(i);
                System.out.println((i+1) + ". " + skill.getName() +
                        " (伤害倍数: " + skill.getDamageMultiplier() + ")");
            }
        }
    }


    //使用技能
    public Skill useSkill(int skillIndex) {
        if (skillIndex >= 0 && skillIndex < skills.size()) {
            return skills.get(skillIndex);
        }
        return null;
    }




// 普通攻击
    public int normalAttack(Random random) {
        int baseDamage = attack;
        int variance = random.nextInt(5) + 1; // 1-5的浮动
        int damage = baseDamage + variance;

        // 10%的暴击几率
        if (random.nextInt(100) < 10) {
            damage = (int)(damage * 1.5);
            System.out.print("暴击！");
        }

        return damage;
    }



    // 受到伤害
    public void takeDamage(int damage) {
        int actualDamage = Math.max(1, damage - defense);
        health -= actualDamage;
        if (health < 0) health = 0;

        System.out.println(name + " 受到 " + actualDamage + " 点伤害");
        System.out.println("剩余生命值: " + health + "/" + maxHealth);
    }



    // 恢复生命
    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) {
            health = maxHealth;
        }
        System.out.println(name + " 恢复 " + amount + " 点生命值");
        System.out.println("当前生命值: " + health + "/" + maxHealth);
    }





    // 获得经验
    public void gainExperience(int exp, Random random) {
        experience += exp;
        System.out.println("获得 " + exp + " 点经验值");
        System.out.println("当前经验: " + experience + "/" + (level * 100));

        // 升级检查
        if (experience >= level * 100) {
            levelUp(random);
        }
    }



    // 升级
    private void levelUp(Random random) {
        level++;
        experience = 0;
        maxHealth += 20;
        health = maxHealth; // 升级时回满生命
        attack += 5;
        defense += 2;

        System.out.println("\n=== 恭喜升级！ ===");
        System.out.println(name + " 升到了 " + level + " 级！");
        System.out.println("生命值: " + maxHealth);
        System.out.println("攻击力: " + attack);
        System.out.println("防御力: " + defense);

        // 设定：20%几率学会新技能
        if (random.nextInt(100) < 20) {
            Skill newSkill = new Skill(skills.size() + 1,
                    "新技能" + (skills.size() + 1), 20);
            learnSkill(newSkill);
        }
    }

    // 显示角色状态
    public void showStatus() {
        System.out.println("\n=== 角色状态 ===");
        System.out.println("名字: " + name);
        System.out.println("等级: " + level);
        System.out.println("生命值: " + health + "/" + maxHealth);
        System.out.println("攻击力: " + attack);
        System.out.println("防御力: " + defense);
        System.out.println("经验值: " + experience + "/" + (level * 100));
        System.out.println("技能数量: " + skills.size());
    }

    // 检查是否存活
    public boolean isAlive() {
        return health > 0;
    }

    // 完全恢复
    public void fullHeal() {
        health = maxHealth;
    }

    // Getter方法
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getLevel() { return level; }
    public ArrayList<Skill> getSkills() { return skills; }













}
