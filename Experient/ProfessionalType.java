
import java.util.ArrayList;
import java.util.List;

public class ProfessionalType extends GeneralType {  

    @Override
    public List<String> insertType(String typeName) {
        List<String> data = new ArrayList<>();
        data.add(String.format("{\"id\":1,\"Name Type\":%s\"}", typeName));
        return data ;
    }

    @Override
    public List<String> getListType() {
        List<String> data = new ArrayList<>();
        data.add("{\"id\":1,\"Name Type\":\"Internship\"\"}");
        return data ;
    }

    @Override
    public String updateType(int id_type, String newTypeName) {
        return "Success";
    }

}
