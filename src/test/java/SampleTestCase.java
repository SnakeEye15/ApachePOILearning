import java.io.IOException;
import java.util.ArrayList;

public class SampleTestCase {
    public static void main(String[] args) throws IOException {
        DataDriven data= new DataDriven();
        ArrayList<String> testdata=data.getData("Add profile","Test");

        for(int i=0;i<testdata.size();i++){
            System.out.println(testdata.get(i));
        }
    }
}
