
import java.util.ArrayList;
import java.util.List;

public class JobVacancy implements JobVacancyService {

    @Override
    public List<String> insertJobVacancy(String jobName) {
        List<String> data = new ArrayList<>();
        data.add(String.format("{\"id\":1,\"job_name\":%s\"}", jobName));
        return data ;
    }

    @Override
    public String updateJobVacancy(Integer id_job, String newJobName) {
        return "Success" ;
    }

    @Override
    public List<String> getListJobVacancy() {
        List<String> data = new ArrayList<>();
        data.add("{\"id\":1,\"job_name\":\"CTO\",\"}");
        return data ;
    }
}
