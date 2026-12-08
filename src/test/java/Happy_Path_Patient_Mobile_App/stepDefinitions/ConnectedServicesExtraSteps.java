package Happy_Path_Patient_Mobile_App.stepDefinitions;

import Happy_Path_Patient_Mobile_App.DemoScreenContainer;
import Happy_Path_Patient_Mobile_App.screens.MobileHealthToolsScreen;
import cap.utilities.TestDataUtil;
import io.cucumber.java.en.And;
import org.testng.Assert;

/**
 * Stage-18 Connected Services mobile steps that are not part of the shared
 * {@code MobileSteps} class. Existing {@code MobileSteps} bindings are reused
 * from the feature; only new step text is defined here.
 */
public class ConnectedServicesExtraSteps {

    private final DemoScreenContainer demoScreenContainer;
    private MobileHealthToolsScreen mobileHealthTools;

    public ConnectedServicesExtraSteps(DemoScreenContainer demoScreenContainer) {
        this.demoScreenContainer = demoScreenContainer;
    }

    @And("I follow the Seek My Health link {string} on {string} and land on {string}")
    public void iFollowTheSeekReturnLinkAndLandOnTheDestination(String linkKey, String siteKey,
                                                                String destinationKey) {
        healthTools().followReturnLink(connectedServiceValue(siteKey), connectedServiceValue(linkKey),
                connectedServiceValue(destinationKey));
    }

    private MobileHealthToolsScreen healthTools() {
        if (mobileHealthTools == null) {
            mobileHealthTools = new MobileHealthToolsScreen(DemoScreenContainer.getMobileDriver());
        }
        return mobileHealthTools;
    }

    private String connectedServiceValue(String key) {
        Assert.assertTrue(key != null && key.matches("&[A-Z0-9_]+&"), "Expected a mobile test-data key");
        String value = TestDataUtil.getValue(key);
        Assert.assertTrue(value != null && !value.trim().isEmpty() && !key.equals(value)
                && !key.substring(1, key.length() - 1).equals(value), "Missing mobile test data for " + key);
        return value.trim();
    }
}
