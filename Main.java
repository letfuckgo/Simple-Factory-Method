public class Main {
    public static void main(String[] args) {
        Human man = HumanFactory.createHuman("M");
        if (man != null) {
            man.say();
        }

        Human woman = HumanFactory.createHuman("W");
        if (woman != null) {
            woman.say();
        }

        // 测试无效参数
        Human unknown = HumanFactory.createHuman("X");
        if (unknown != null) {
            unknown.say();
        }
    }
}