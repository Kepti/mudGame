package mudGame;

import java.io.*;
import java.util.ArrayList;
import java.util.Properties;

public class SaveManager {
    private static final String SAVE_FILE = "game_save.dat";

    public static void saveGame(player player) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            // 创建存档数据对象

            GameSave saveData = new GameSave(
                    player.getName(),
                    player.getHealth(),
                    player.getMaxHealth(),
                    player.getAttack(),
                    player.getDefense(),
                    player.getLevel(),
                    player.getExperience(),
                    player.getSkills()
            );
            oos.writeObject(saveData);
            System.out.println("游戏已保存！");
        } catch (IOException e) {
            System.out.println("保存失败: " + e.getMessage());
        }
    }

    public static GameSave loadGame() {
        File saveFile = new File(SAVE_FILE);
        if (!saveFile.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SAVE_FILE))) {
            GameSave saveData = (GameSave) ois.readObject();
            System.out.println("游戏读取成功！");
            return saveData;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("读取存档失败: " + e.getMessage());
            return null;
        }
    }

    public static boolean saveExists() {
        return new File(SAVE_FILE).exists();
    }
}
