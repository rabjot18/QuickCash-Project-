package com.example.template;

import android.content.Context;
import android.widget.Toast;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.template.model.User;
import com.example.template.model.JobPosting;
import com.example.template.util.RoleSwitchUtil;
import com.google.ar.core.Config;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.shadows.ShadowToast;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
//@Config(sdk = 28) // Use the appropriate SDK version
public class US6UnitTest {

    private Context context;
    private ArrayList<JobPosting> jobList;
    private String testId;

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext(); // Get the application context
        jobList = new ArrayList<>(); // Initialize jobList
        testId = "testId";
    }

    @Test
    public void checkDashboardUpdateEmployee() {
        boolean result = RoleSwitchUtil.updateDashboard(context, "Employee", jobList, testId);
        assertTrue(result);
    }

    @Test
    public void checkDashboardUpdateEmployer(){
        boolean result = RoleSwitchUtil.updateDashboard(context, "Employer", jobList, testId);
        assertTrue(result);
    }

    /*
    *  Citation:
    * Found solution here: https://stackoverflow.com/questions/59433746/unit-test-for-toast-message-content-using-robolectric
    * */
    @Test
    public void verifyToastMessageEmployer(){
        RoleSwitchUtil.updateDashboard(context, "Employer", jobList, testId);
        String expectedToastText = "Switched to Employer mode";
        String actualToastText = ShadowToast.getTextOfLatestToast();
        assertEquals(expectedToastText, actualToastText);
    }

    @Test
    public void verifyToastMessageEmployee(){
        RoleSwitchUtil.updateDashboard(context, "Employee", jobList, testId);
        String expectedToastText = "Switched to Employee mode";
        String actualToastText = ShadowToast.getTextOfLatestToast();
        assertEquals(expectedToastText, actualToastText);
    }
}
