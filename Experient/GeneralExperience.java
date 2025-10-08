import java.util.List;

public abstract class  GeneralExperience {
    public abstract List<String> insertExperience(String experienceName);
    public abstract List<String> getListExperience();
    public abstract String updateExperience(Integer id_experience,String newExperienceName);
    public abstract String deleteExperience(Integer id_experience);
}
