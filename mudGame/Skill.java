package mudGame;
import java.io.Serializable;

public class Skill {

        //2个技能：火球和治疗




    private int id;
    private String name;
    private int damageMultiplier;  //伤害百分比

    public Skill(int id, String name, int damageMultiplier) {
        this.id = id;
        this.name = name;
        this.damageMultiplier = damageMultiplier;
    }




        private static final long serialVersionUID = 1L;

    //使用技能
    public int use(int baseAttack, java.util.Random random) {
        System.out.println("使用了技能: " + name);


        int baseDamage = (baseAttack * damageMultiplier) / 10;   // 计算基础伤害

        // 增加随机浮动
        int variance = random.nextInt(10) + 1; // 1-10的浮动
        int totalDamage = baseDamage + variance;

        // 设定技能有20%的暴击率
        if (random.nextInt(100) < 20) {
            totalDamage = (int)(totalDamage * 1.5);
            System.out.print("技能暴击！");
        }

        // 增加一点特殊效果
        if (id == 1) { // 火球术
            if (random.nextInt(100) < 15) { // 15%几率附加伤害
                int extraDamage = random.nextInt(5) + 1;
                totalDamage += extraDamage;
                System.out.print(" 附加燃烧伤害！");
            }
        } else if (id == 2) { // 治疗术

            totalDamage = -totalDamage;
            System.out.println("恢复了 " + (-totalDamage) + " 点生命值");
        }

        return totalDamage;
    }

    // Getter方法
    public String getName() { return name; }
    public int getId() { return id; }
    public int getDamageMultiplier() { return damageMultiplier; }










}
