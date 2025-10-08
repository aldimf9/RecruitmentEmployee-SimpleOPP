import java.util.List;

public abstract class GeneralType {
    public abstract List<String> insertType(String typeName);
    public abstract List<String> getListType();
    public abstract String updateType(int id_type, String newTypeName);
}
