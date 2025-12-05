package mudGame;
import java.util.Scanner;
import java.util.Random;
public class Battle {

    public void enter(player player, Scanner scanner, Random random) {
        System.out.println("进入竞技场");

        boolean inArena = true;
        int enemiesDefeated = 0;

        while (inArena && player.isAlive()) {

            // 创建NPC
            String[] enemyNames = {"哥布林", "兽人", "骷髅", "狼人"};
            String enemyName = enemyNames[random.nextInt(enemyNames.length)];

            //等级
            int enemyLevel = Math.max(1, player.getLevel() + random.nextInt(3) - 1);
            npc enemy = new npc(enemyName, enemyLevel, random);

            System.out.println("\n出现了一个敌人: " + enemyName + " (等级 " + enemyLevel + ")");

            // 开始战斗
            boolean fighting = true;
            while (fighting && player.isAlive() && enemy.isAlive()) {
                System.out.println("\n--- 战斗回合 ---");
                System.out.print("你的状态: " + player.getHealth() + "/" + player.getMaxHealth() + " HP");
                System.out.print("  |  ");
                enemy.showStatus();
                System.out.println();

                // 玩家回合
                System.out.println("\n你的回合:");
                System.out.println("1. 普通攻击");
                System.out.println("2. 使用技能");
                System.out.println("3. 查看状态");
                System.out.println("4. 逃跑");
                System.out.print("请选择: ");

                int choice = GetMain.getIntInput(scanner, 1, 4);

                switch (choice) {
                    case 1:
                        // 普通攻击
                        int playerDamage = player.normalAttack(random);
                        enemy.takeDamage(playerDamage);
                        System.out.println("你对 " + enemy.getName() + " 造成了 " + playerDamage + " 点伤害");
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
                                player.heal(-skillDamage);
                            } else {
                                // 攻击技能
                                enemy.takeDamage(skillDamage);
                                System.out.println("技能对 " + enemy.getName() + " 造成 " + skillDamage + " 点伤害");
                            }
                        }
                        break;

                    case 3:
                        player.showStatus();
                        continue; // 不结束回合

                    case 4:
                        // 逃跑
                        if (random.nextInt(100) < 50) { // 50%逃跑成功几率
                            System.out.println("你成功逃跑了！");
                            fighting = false;
                            continue;
                        } else {
                            System.out.println("逃跑失败！");
                        }
                        break;
                }

                // 检查敌人是否被击败
                if (!enemy.isAlive()) {
                    System.out.println("\n=== 胜利！ ===");
                    System.out.println("你击败了 " + enemy.getName());
                    int exp = enemy.getExpReward();
                    System.out.println("获得 " + exp + " 点经验值");
                    player.gainExperience(exp, random);
                    enemiesDefeated++;

                    // 恢复部分生命
                    int healAmount = random.nextInt(10) + 5;
                    player.heal(healAmount);
                    System.out.println("战斗后恢复了 " + healAmount + " 点生命值");

                    fighting = false;
                    break;
                }

                // 敌人回合
                System.out.println("\n" + enemy.getName() + " 的回合:");
                int enemyDamage = enemy.normalAttack();
                player.takeDamage(enemyDamage);

                // 检查玩家是否被击败
                if (!player.isAlive()) {
                    System.out.println("\n=== 你被击败了 ===");
                    System.out.println("击败了 " + enemiesDefeated + " 个敌人");
                    player.fullHeal(); // 恢复生命
                    fighting = false;
                    inArena = false;
                }
            }

            if (player.isAlive() && inArena) {
                System.out.println("\n继续挑战下一个敌人？");
                System.out.println("1. 继续战斗");
                System.out.println("2. 离开竞技场");
                System.out.print("请选择: ");

                int continueChoice = GetMain.getIntInput(scanner, 1, 2);
                if (continueChoice == 2) {
                    inArena = false;
                    System.out.println("你离开了竞技场，总共击败了 " + enemiesDefeated + " 个敌人");
                }
            }
        }
    }









}
