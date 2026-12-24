
package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    public HomePage(WebDriver givenDriver) {
        super(givenDriver);
    }

    @FindBy(css = "img.avatar")
    private WebElement userAvatarIcon;

    @FindBy(css = "[type='search']")
    private WebElement searchField;

    @FindBy(css = "[data-test='view-all-songs-btn']")
    private WebElement viewAllButton;

    @FindBy(xpath = "//section[@id='songResultsWrapper']//tr[contains(@class,'song-item')][1]")
    private WebElement firstSong;

    @FindBy(css = "[title='Add selected songs to…']")
    private WebElement addToButton;

    @FindBy(css = "[data-testid='sidebar-create-playlist-btn']")
    private WebElement createANewPlaylistPlusButton;

    @FindBy(css = "[data-testid='playlist-context-menu-create-simple']")
    private WebElement createANewPlayListButton;

    @FindBy(css = "[data-testid='playlist-context-menu-create-smart']")
    private WebElement createANewSmartPlaylistButton;

    @FindBy(css = "[name='name']")
    private WebElement playlistField;

    @FindBy(xpath = "//i[@data-testid='play-next-btn']")
    private WebElement nextSongButton;

    @FindBy(xpath = "//span[@data-testid='play-btn']")
    private WebElement playResumeButton;

    @FindBy(xpath = "//div[@data-testid='sound-bar-play']")
    private WebElement soundBar;

    @FindBy(css = "[title='Delete this playlist']")
    private WebElement deletePlaylistXButton;

    @FindBy(xpath = "//*[@id='playlists']//nav/ul/li[1]")
    private WebElement editButton;

    @FindBy(css = "[class='album-thumb-wrapper']")
    private WebElement player;

    @FindBy(css = "[class='home']")
    private WebElement homePageButton;




    public WebElement playlistByNameFromSideBar(String playlistName) {
        return findElementByXpath(
                "//section[@id='playlists']//li/a[normalize-space(.)='"
                        + playlistName + "']"
        );
    }

    public WebElement playListNameFromAddTo(String playlistName) {
        return findElementByXpath(
                "//section[@id='songResultsWrapper']//li[normalize-space(.)='"
                        + playlistName + "']"
        );
    }



    public HomePage clickHomePageButton() {
        click(homePageButton);
        return this;
    }


    public HomePage plusButton() {
        click(createANewPlaylistPlusButton);
        return this;
    }

    public HomePage newPlaylistButton() {

        wait.until(ExpectedConditions.visibilityOf(
                createANewPlayListButton
        ));

        click(createANewPlayListButton);

        return this;
    }

    public HomePage setPlaylistName(String newPlaylistName) {
        findElement(playlistField).click();
        findElement(playlistField).sendKeys(Keys.chord(Keys.CONTROL, "A"));
        findElement(playlistField).sendKeys(newPlaylistName);
        findElement(playlistField).sendKeys(Keys.ENTER);
        return this;
    }

    public HomePage clickEnterOnKeyboard() {
        findElement(playlistField).sendKeys(Keys.ENTER);
        return this;
    }


    public HomePage choosePlayListFromAddTo(String playlistName) {
        click(playListNameFromAddTo(playlistName));
        return this;
    }

    public HomePage choosePlayListFromSideBar(String playlistName) {
        click(playlistByNameFromSideBar(playlistName));
        return this;
    }

    public HomePage contextClickPlayListFromSideBar(String playlistName) {
        contextClick(playlistByNameFromSideBar(playlistName));
        return this;
    }

    public HomePage doubleClickPlaylistFromSideBar(String playlistName) {
        doubleClick(playlistByNameFromSideBar(playlistName));
        return this;
    }


    public HomePage clickEditButton() {
        click(editButton);
        return this;
    }


    public HomePage deletePlaylistByXButton() {
        click(deletePlaylistXButton);
        return this;
    }

    public HomePage deletePlaylist(String playlistName) {
        choosePlayListFromSideBar(playlistName);
        deletePlaylistByXButton();
        return this;
    }


    public HomePage setSearchField(String text) {
        findElement(searchField).clear();
        findElement(searchField).sendKeys(text);
        return this;
    }

    public HomePage clickViewAllButton() {
        click(viewAllButton);
        return this;
    }

    public HomePage clickFirstSong() {
        click(firstSong);
        return this;
    }

    public HomePage clickAddToButton() {
        click(addToButton);
        return this;
    }



    public HomePage clickNextSongButton() {
        hover(player);
        click(nextSongButton);
        return this;
    }

    public HomePage clickPlayResumeButton() {
        hover(player);
        click(playResumeButton);
        return this;
    }

    public WebElement getSoundBar() {
        return findElement(soundBar);
    }

    public WebElement getUserAvatar() {
        return findElement(userAvatarIcon);
    }
}