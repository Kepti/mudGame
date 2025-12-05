package mudGame;

import java.util.Scanner;
import java.util.Random;



public class train {




    public void enter(player player, Scanner scanner, Random random) {
        System.out.println("\n=== 进入练习场 ===");
        System.out.println("这里有一个训练木桩，你可以练习你的技能");

        boolean training = true;
        int trainingDummyHealth = 1000; // 训练木桩的生命值

        while (training && player.isAlive()) {
            System.out.println("\n=== 训练场 ===");
            System.out.println("你的生命值: " + player.getHealth() + "/" + player.getMaxHealth());
            System.out.println("训练木桩剩余耐久: " + trainingDummyHealth);
            System.out.println("1. 普通攻击");
            System.out.println("2. 使用技能");
            System.out.println("3. 休息恢复");
            System.out.println("4. 离开练习场");
            System.out.print("请选择: ");

            int choice = GetMain.getIntInput(scanner, 1, 4);

            switch (choice) {
                case 1:
                    // 普通攻击木桩
                    int damage = player.normalAttack(random);
                    trainingDummyHealth -= damage;
                    System.out.println("你对训练木桩造成了 " + damage + " 点伤害");

                    // 有30%的几率获得经验
                    if (random.nextInt(100) < 30) {
                        int exp = random.nextInt(3) + 1; // 1-3点经验
                        player.gainExperience(exp, random);
                    }
                    break;

                case 2:
                    // 使用技能
                    if (player.getSkills().isEmpty()) {
                        System.out.println("你还没有学会任何技能");
                        break;
                    }

                    player.showSkills();
                    System.out.print("选择要使用的技能: ");
                    int skillChoice = GetMain.getIntInput(scanner, 1, player.getSkills().size()) - 1;

                    Skill skill = player.useSkill(skillChoice);
                    if (skill != null) {
                        int skillDamage = skill.use(player.getAttack(), random);

                        if (skill.getId() == 2) {
                            // 治疗术
                            player.heal(-skillDamage); // 因为治疗术返回负值
                        } else {
                            // 攻击技能
                            trainingDummyHealth -= skillDamage;
                            System.out.println("技能对训练木桩造成 " + skillDamage + " 点伤害");
                        }

                        // 技能练习有50%的几率获得经验
                        if (random.nextInt(100) < 50) {
                            int exp = random.nextInt(5) + 2; // 2-6点经验
                            player.gainExperience(exp, random);
                        }
                    }
                    break;

                case 3:
                    // 休息恢复
                    int healAmount = random.nextInt(10) + 5; // 恢复5-15点生命
                    player.heal(healAmount);
                    System.out.println("休息了一会儿，恢复了 " + healAmount + " 点生命值");
                    break;

                case 4:
                    training = false;
                    System.out.println("离开了练习场");
                    break;
            }

            // 如果木桩被打坏了，需要重置
            if (trainingDummyHealth <= 0) {
                System.out.println("\n训练木桩被打坏了！");
                System.out.println("获得10点经验奖励");
                player.gainExperience(10, random);
                trainingDummyHealth = 1000; // 重置木桩
            }
        }

        if (!player.isAlive()) {
            System.out.println("你在练习中昏倒了...");
            player.fullHeal(); // 恢复生命
        }
    }



}
