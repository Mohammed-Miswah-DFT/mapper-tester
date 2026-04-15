import com.s1.arch.utilities.ObjectId;
import com.s1.arch.utilities.S1Date;
import config.MyBatisConfig;
import mapper.Mapper;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        String dbChoice = args.length > 0 ? args[0] : "postgres"; // default db1
        String configFile = dbChoice.equalsIgnoreCase("oracle") ? "oracle.xml" : "postgres.xml";

        SqlSessionFactory sqlSessionFactory = MyBatisConfig.getSqlSessionFactory(configFile);

        try (SqlSession session = sqlSessionFactory.openSession()) {
            Mapper mapper = session.getMapper(Mapper.class);



            //Changes from here
//--------------------------------------------------------------------------------------------------------------------
            String fromDateStr = "2025-03-09 00:00:00.000";
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");

            Date fromDate = sdf.parse(fromDateStr);

            String toDateStr = "2026-03-09 23:59:59.999";
            Date toDate = sdf.parse(toDateStr);

            List<Integer> paymentTypes = new ArrayList<>();
            paymentTypes.add(90);
            paymentTypes.add(91);
            paymentTypes.add(95);
            paymentTypes.add(96);
            paymentTypes.add(259);
            paymentTypes.add(317);

            List<Integer> transferTypes = new ArrayList<>();
            transferTypes.add(60);
            transferTypes.add(61);
            transferTypes.add(62);
            transferTypes.add(63);
            transferTypes.add(64);
            transferTypes.add(67);


            boolean isPPDCrEntitled = true;
            boolean isPPDDrEntitled = true;
            boolean isCCDCrEntitled = true;
            boolean isCCDDrEntitled = true;
            boolean isCTXEntitled = true;
            boolean isIATDrEntitled = true;
            boolean isIATCrEntitled = true;
            boolean isDOMIATCrEntitled = true;
            boolean isDOMIATDrEntitled = true;

            boolean isBasicACHEnabled = true;


            Long data = mapper.getCount(
                    new ObjectId(3086002),          // customerOid
                    new ObjectId(9162017),          // userPrincipalOid
                    new S1Date(fromDate),           // fromDate
                    new S1Date(toDate),             // toDate
                    true,                           // includeAchPayments
                    true,                           // includeWirePayments
                    true,                           // includeTransferPayments
                    true,                           // includeIPPayments
                    paymentTypes,                   // paymentTypes

                    isPPDCrEntitled,
                    isPPDDrEntitled,
                    isCCDCrEntitled,
                    isCCDDrEntitled,
                    isCTXEntitled,
                    isIATDrEntitled,
                    isIATCrEntitled,
                    isDOMIATCrEntitled,
                    isDOMIATDrEntitled,
                    transferTypes,
                    true,
                    new ObjectId(5584003),
                    1,
                    isBasicACHEnabled,
                    38410974,
                    "oracle"
            );

            System.out.println("Total Count: "+ data);
//            not need to print as we already use dbspy for it
//            but if you want to do modification on this data this is how you would go about doing it
//            data.forEach(System.out::println);
        }
    }
}

