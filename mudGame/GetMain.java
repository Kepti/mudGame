package mudGame;

import java.util.Scanner;
import java.util.Random;

public class GetMain {


    /*public static void main(String[] args){

        System.out.println("欢迎来到游戏");
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("请输入角色名: ");
        String playerName = scanner.nextLine();



        player player = new player(playerName, 100, 20, 10, 1);


        player.learnSkill(new Skill(1, "火球术", 15));
        player.learnSkill(new Skill(2, "治疗术", 10));

        System.out.println("创建角色完成！");
        System.out.println("名字: " + player.getName());
        System.out.println("生命值: " + player.getHealth() + "/" + player.getMaxHealth());
        System.out.println("攻击力: " + player.getAttack());
        System.out.println("防御力: " + player.getDefense());
        System.out.println("等级: " + player.getLevel());

        boolean playing = true;
        while (playing) {
            System.out.println("\n=== 主菜单 ===");
            System.out.println("1. 进入练习场");
            System.out.println("2. 挑战NPC");
            System.out.println("3. 查看角色状态");
            System.out.println("4. 查看技能");
            System.out.println("5. 退出游戏");
            System.out.print("请选择: ");

            int choice = getIntInput(scanner, 1, 5);

            switch (choice) {
                case 1:
                    // 练习场景
                    train training = new train();
                    training.enter(player, scanner, random);
                    break;
                case 2:
                    // 战斗场景
                    Battle combat = new Battle();
                    combat.enter(player, scanner, random);
                    break;
                case 3:
                    player.showStatus();
                    break;
                case 4:
                    player.showSkills();
                    break;
                case 5:
                    playing = false;
                    System.out.println("游戏已退出");
                    break;
            }
        }
        scanner.close();
    }

    // 获取整数输入
    public static int getIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.print("请输入" + min + "-" + max + "之间的数字: ");
            } catch (NumberFormatException e) {
                System.out.print("请输入数字: ");
            }
        }
    }*/




    public static void main(String[] args) {
        System.out.println("欢迎来到游戏");
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        player player = null;

        // 检查是否有存档
        if (SaveManager.saveExists()) {
            System.out.println("\n发现存档文件！");
            System.out.println("1. 读取存档");
            System.out.println("2. 新建游戏");
            System.out.print("请选择: ");

            int loadChoice = getIntInput(scanner, 1, 2);

            if (loadChoice == 1) {
                GameSave saveData = SaveManager.loadGame();
                if (saveData != null) {
                    player = createPlayerFromSave(saveData);
                    System.out.println("角色加载完成！");
                } else {
                    System.out.println("读取存档失败，创建新角色");
                    player = createNewPlayer(scanner);
                }
            } else {
                player = createNewPlayer(scanner);
            }
        } else {
            player = createNewPlayer(scanner);
        }

        boolean playing = true;
        while (playing) {
            System.out.println("\n=== 主菜单 ===");
            System.out.println("1. 进入练习场");
            System.out.println("2. 挑战NPC");
            System.out.println("3. 查看角色状态");
            System.out.println("4. 查看技能");
            System.out.println("5. 保存游戏");
            System.out.println("6. 退出游戏");
            System.out.print("请选择: ");

            int choice = getIntInput(scanner, 1, 6);

            switch (choice) {
                case 1:
                    train training = new train();
                    training.enter(player, scanner, random);
                    break;
                case 2:
                    Battle combat = new Battle();
                    combat.enter(player, scanner, random);
                    break;
                case 3:
                    player.showStatus();
                    break;
                case 4:
                    player.showSkills();
                    break;
                case 5:
                    SaveManager.saveGame(player);
                    break;
                case 6:
                    System.out.println("是否保存游戏？");
                    System.out.println("1. 保存并退出");
                    System.out.println("2. 直接退出");
                    System.out.println("3. 取消");
                    System.out.print("请选择: ");

                    int exitChoice = getIntInput(scanner, 1, 3);
                    if (exitChoice == 1) {
                        SaveManager.saveGame(player);
                        playing = false;
                    } else if (exitChoice == 2) {
                        playing = false;
                    }
                    break;
            }
        }
        scanner.close();
    }

    // 从存档创建玩家
    private static player createPlayerFromSave(GameSave saveData) {
        player player = new player(
                saveData.getPlayerName(),
                saveData.getMaxHealth(),
                saveData.getAttack(),
                saveData.getDefense(),
                saveData.getLevel()
        );

        // 设置当前生命值
        player.setHealth(saveData.getHealth());

        // 设置经验值（需要在player类中添加setExperience方法）
        player.setExperience(saveData.getExperience());

        // 添加技能
        for (SkillSave skillSave : saveData.getSkills()) {
            player.learnSkill(skillSave.toSkill());
        }

        return player;
    }

    // 创建新玩家（原有逻辑）
    private static player createNewPlayer(Scanner scanner) {
        System.out.print("请输入角色名: ");
        String playerName = scanner.nextLine();

        player player = new player(playerName, 100, 20, 10, 1);
        player.learnSkill(new Skill(1, "火球术", 15));
        player.learnSkill(new Skill(2, "治疗术", 10));

        System.out.println("创建角色完成！");
        player.showStatus();

        return player;
    }

    // 获取整数输入（原有方法）
    public static int getIntInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int input = Integer.parseInt(scanner.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.print("请输入" + min + "-" + max + "之间的数字: ");
            } catch (NumberFormatException e) {
                System.out.print("请输入数字: ");
            }
        }
    }


    }



