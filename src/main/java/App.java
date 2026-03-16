import com.s1.arch.utilities.ObjectId;
import com.s1.arch.utilities.S1Date;
import config.MyBatisConfig;
import mapper.UserMapper;
import model.User;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App {
    public static void main(String[] args) {
        String dbChoice = args.length > 0 ? args[0] : "postgres"; // default db1
        String configFile = dbChoice.equalsIgnoreCase("oracle") ? "oracle.xml" : "postgres.xml";

        SqlSessionFactory sqlSessionFactory = MyBatisConfig.getSqlSessionFactory(configFile);

        try (SqlSession session = sqlSessionFactory.openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);

            //Create Parameter objects or the criteria object here



            Long data = mapper.getAllUsers(true, true, true, true, true, true, true, true, new ArrayList<>(Arrays.asList(98,259)),
                    true, true, true, new ObjectId(9462021),new ObjectId(3119002), new S1Date(), new S1Date(), new ArrayList<>(Arrays.asList(60,61,62,63,64,67)), true

                    );

//            data.forEach(System.out::println);
        }
    }
}
