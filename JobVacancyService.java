import java.util.List;

public interface JobVacancyService {
    public List<String> insertJobVacancy(String jobName);
    public String updateJobVacancy(Integer id_job,String newJobName);
    public List<String> getListJobVacancy();
}
