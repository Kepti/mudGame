package mudGame;


import java.io.Serializable;
import java.util.ArrayList;

public class GameSave implements Serializable {


    private static final long serialVersionUID = 1L;
    private String playerName;
    private int health;
    private int maxHealth;
    private int attack;
    private int defense;
    private int level;
    private int experience;
    private ArrayList<SkillSave> skills;

    public GameSave(String playerName, int health, int maxHealth, int attack,
                    int defense, int level, int experience, ArrayList<Skill> skills) {
        this.playerName = playerName;
        this.health = health;
        this.maxHealth = maxHealth;
        this.attack = attack;
        this.defense = defense;
        this.level = level;
        this.experience = experience;
        this.skills = new ArrayList<>();

        // 转换技能为可序列化的格式
        for (Skill skill : skills) {
            this.skills.add(new SkillSave(skill.getId(), skill.getName(), skill.getDamageMultiplier()));
        }
    }


    public String getPlayerName() { return playerName; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
    public int getLevel() { return level; }
    public int getExperience() { return experience; }
    public ArrayList<SkillSave> getSkills() { return skills; }
}

class SkillSave implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private int damageMultiplier;

    public SkillSave(int id, String name, int damageMultiplier) {
        this.id = id;
        this.name = name;
        this.damageMultiplier = damageMultiplier;
    }

    public Skill toSkill() {
        return new Skill(id, name, damageMultiplier);
    }

    // Getter方法
    public int getId() { return id;}
    public String getName() { return name; }
    public int getDamageMultiplier() { return damageMultiplier; }
}