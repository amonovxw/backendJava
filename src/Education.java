import java.util.ArrayList;
import java.util.List;

public class Education {
    String name;
    List<Group> groups;

    public Education(String name) {
        this.name = name;
        this.groups = new ArrayList<>();
    }

    void printAllGroups() {
        if (groups.isEmpty()) {
            System.out.println("Group list is empty");
            return;
        }
        for (int i = 0; i < groups.size(); i++) {
            System.out.println((i + 1) + ": " + groups.get(i).name);
        }
    }

    void addGroup(String groupName) {
        Group group = new Group();
        group.name = groupName;
        groups.add(group);
        System.out.println("✅ Group \"" + groupName + "\" added successfully!");
    }
}
