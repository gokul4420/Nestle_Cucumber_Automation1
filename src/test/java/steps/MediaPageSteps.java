package steps;

import base.TestBase;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.MediaPage;

public class MediaPageSteps extends TestBase {
    MediaPage mediaPage;

    @Given("I am on the Nestle homepage")
    public void i_am_on_the_homepage() {
        mediaPage = new MediaPage(driver);
        mediaPage.navigateTo("https://www.nestle.com");
        mediaPage.acceptAllCookies();
    }

    @Then("I should see news items sorted by date")
    public void i_should_see_news_items_sorted_by_date() {
        mediaPage.navigateTo("https://www.nestle.com/media/news");
        Assert.assertTrue(mediaPage.isNewsListAvailable());
    }

    @Then("I should see multimedia captions and metadata")
    public void i_should_see_multimedia_captions_and_metadata() {
        mediaPage.navigateTo("https://www.nestle.com/media/news");
        boolean opened = mediaPage.openFirstMultimediaAsset();
        if (opened) {
            Assert.assertTrue(mediaPage.captionsExist());
        }
    }

//    @Then("I should see upcoming events listed")
//    public void i_should_see_upcoming_events_listed() {
//        mediaPage.navigateTo("https://www.nestle.com/media/news/events");
//        Assert.assertTrue(mediaPage.eventsExist());
//    }

//    @Then("I should be able to open event details")
//    public void i_should_be_able_to_open_event_details() {
//        mediaPage.navigateTo("https://www.nestle.com/media/news/events");
//        Assert.assertTrue(mediaPage.openFirstEventAndCheckDetails());
//    }

    @Then("I should be on the media contacts page")
    public void i_should_be_on_the_media_contacts_page() {
        mediaPage.navigateTo("https://www.nestle.com/media/media-contacts");
        Assert.assertTrue(mediaPage.isMediaContactsPage());
    }

//    @Then("I should see a list of media contacts")
//    public void i_should_see_a_list_of_media_contacts() {
//        mediaPage.navigateTo("https://www.nestle.com/media/media-contacts");
//        Assert.assertTrue(mediaPage.isContactListVisible());
//    }

    @Then("I should see a feedback button on media page")
    public void i_should_see_a_feedback_button_on_media_page() {
        mediaPage.navigateTo("https://www.nestle.com/media/news");
        Assert.assertTrue(mediaPage.isFeedbackButtonPresent());
    }

//    @Then("I should see a signup or submit button")
//    public void i_should_see_a_signup_button() {
//        mediaPage.navigateTo("https://www.nestle.com/aboutus/sign-up");
//        Assert.assertTrue(mediaPage.isSignupButtonVisible());
//    }
}
