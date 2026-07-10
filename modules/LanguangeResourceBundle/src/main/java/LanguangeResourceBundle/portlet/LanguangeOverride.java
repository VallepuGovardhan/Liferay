//package LanguangeResourceBundle.portlet;
//
//import com.liferay.portal.kernel.language.UTF8Control;
//
//import java.util.Enumeration;
//import java.util.ResourceBundle;
//
//import org.osgi.service.component.annotations.Component;
//
//@Component(
//    property = {
//        "language.id=en_US" // Specifies that this bundle targets US English
//    },
//    service = ResourceBundle.class
//)
//public class LanguangeOverride extends ResourceBundle {
//
//    // Safely load the underlying physical properties file
//    // Note: Ensure your file name matches the typo in your path if you named the folder "Languange"
//    private  ResourceBundle bundle = ResourceBundle.getBundle(
//        "content.Language", 
//        UTF8Control.INSTANCE
//    );
//
//    @Override
//    protected Object handleGetObject(String key) {
//      
//     return bundle.getObject(key);
//    }
//
//    @Override
//    public Enumeration<String> getKeys() {
//        return bundle.getKeys();
//    }
//}




package LanguangeResourceBundle.portlet;

import com.liferay.portal.kernel.language.UTF8Control;

import java.util.Enumeration;
import java.util.Locale;
import java.util.ResourceBundle;

import org.osgi.service.component.annotations.Component;

@Component(
    immediate = true,
    property = {
        "language.id=en_US"
    },
    service = ResourceBundle.class
)
public class LanguangeOverride extends ResourceBundle {

    private final ResourceBundle bundle;

    public LanguangeOverride() {

        bundle = ResourceBundle.getBundle(
            "content.Language",
            Locale.US,
            getClass().getClassLoader(),
            UTF8Control.INSTANCE
        );
    }

    @Override
    protected Object handleGetObject(String key) {

        if (bundle != null && bundle.containsKey(key)) {
            return bundle.getObject(key);
        }

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return bundle.getKeys();
    }
}