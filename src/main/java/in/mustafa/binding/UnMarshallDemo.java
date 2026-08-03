package in.mustafa.binding;

import in.mustafa.binding.Customer;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;
import java.io.File;

public class UnMarshallDemo {

    public static void main(String[] args) throws Exception {

        File f = new File("customer.xml");

        JAXBContext context =
                JAXBContext.newInstance(Customer.class);

        Unmarshaller unmarshaller = context.createUnmarshaller();

        Object object = unmarshaller.unmarshal(f);

        Customer c = (Customer) object;

        System.out.println(c);
    }
}