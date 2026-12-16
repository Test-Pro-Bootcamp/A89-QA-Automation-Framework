package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class HomePage extends BasePage {
    public HomePage(WebDriver givenDriver){
            super(givenDriver);
}


@FindBy(css="img.avatar")
        WebElement userAvatarIcon;
    @FindBy(css="[type='search']")
    WebElement searchFiled;
    @FindBy(css="[data-test='view-all-songs-btn']")
    WebElement viewAllButton;
    @FindBy(xpath="//section[@id='songResultsWrapper'] //tr[@class='song-item'][1]")
    WebElement firstSong;
    @FindBy(css="[title='Add selected songs to…']")
    WebElement addToButton;
    @FindBy(css="[class='fa fa-plus-circle create']")
    WebElement createANewPlaylistPlusButton;
    @FindBy(css="[data-testid='playlist-context-menu-create-simple']")
    WebElement createANewPlayListButton;
    @FindBy(css="[data-testid='playlist-context-menu-create-smart']")
    WebElement createANewSmartPlaylistButton;
    @FindBy(css="[name='name']")
    WebElement playlistField;
    @FindBy(xpath="//i[@data-testid='play-next-btn']")
    WebElement nextSongButton;
    @FindBy(xpath="//span[@data-testid='play-btn']")
    WebElement playResumeButton;
    @FindBy(xpath="//div[@data-testid='sound-bar-play']")
    WebElement soundBar;
    @FindBy(css="[title='Delete this playlist']")
    WebElement deletePlaylistXButton;
    @FindBy(xpath="//*[@id='playlists']//nav/ul/li[1]")
    WebElement editButton;
    @FindBy(css="[class='album-thumb-wrapper']")
    WebElement player;


    public WebElement playlistByNameFromSideBar(String playlistName) {
        return findElement("//section[@id='playlists']//li/a[contains(text(),'" + playlistName + "')]"
        );
    }


public WebElement playListNameFromAddTo(String playlistName) {
    return driver.findElement( By.xpath("//section[@id='songResultsWrapper']//li[contains(text(),'" + playlistName + "')]"));
}

public void plusButton() {
    click(createANewPlaylistPlusButton);
}
public void newPlaylistButton(){
        click(createANewPlayListButton);
}

public void setPlaylistName(String newPlaylistName) {

    click(playlistField);

    playlistField.sendKeys(Keys.chord(Keys.CONTROL, "A"));
    playlistField.sendKeys(newPlaylistName);
    playlistField.sendKeys(Keys.ENTER);
    }



public void choosePlayListFromAddTo(String playlistName) {
    click(playListNameFromAddTo(playlistName));

}

public void choosePlayListFromSideBar(String playlistName) {
       playlistByNameFromSideBar(playlistName).click();
}
public void contextClickPlayListFromSideBar(String playlistName) {
    contextClick(playlistByNameFromSideBar(playlistName));
}

public void doubleClickPlaylistFromSideBar(String playlistName) {
    doubleClick(playlistByNameFromSideBar(playlistName));

}

public void deletePlaylistByXButton(){
    click(deletePlaylistXButton);
}

public void clickEditButton() {
   editButton.click();
}


public void setSearchFiled(String text){
   searchFiled.clear();
  searchFiled.sendKeys(text);
}

public void clickViewAllButton(){
    viewAllButton.click();
}

public void clickFirstSong(){
   firstSong.click();
}

public void clickAddToButton(){
  addToButton.click();
}

public void clickNextSongButton(){
    hoverPlay(player);
    nextSongButton.click();
}

public void clickPlayResumeButton(){
    hoverPlay(player);
   playResumeButton.click();
}

public WebElement getSoundBar(){
        return soundBar;
}

public WebElement getUserAvatar(){
    return userAvatarIcon;
}


}

