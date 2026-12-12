package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class HomePage extends BasePage {
    public HomePage(WebDriver givenDriver){
            super(givenDriver);
}


By userAvatarIcon= By.cssSelector("img.avatar");
By searchFiled=By.cssSelector("[type='search']");
By viewAllButton=By.cssSelector("[data-test='view-all-songs-btn']");
By firstSong=By.xpath("//section[@id='songResultsWrapper'] //tr[@class='song-item'][1]");
By addToButton=By.cssSelector("[title='Add selected songs to…']");
By createANewPlaylistPlusButton=By.cssSelector("[data-testid='sidebar-create-playlist-btn']");
By createANewPlayListButton=By.cssSelector("[data-testid='playlist-context-menu-create-simple']");
By CreateANewSmartPlaylistButton=By.cssSelector("[data-testid='playlist-context-menu-create-smart']");
By playlistField =By.cssSelector("[data-testid='inline-playlist-name-input']");
By notificationMsg=By.cssSelector("div.success.show");
By nextSongButton=By.xpath("//i[@data-testid='play-next-btn']");
By PlayResumeButton=By.xpath("//span[@data-testid='play-btn']");
By soundBar=By.xpath("//div[@data-testid='sound-bar-play']");
By deletePlaylistXBotton=By.cssSelector("[title='Delete this playlist']");
By editButton=By.xpath("//*[@id='playlists']//nav/ul/li[1]");


public By playlistByNameFromSideBar(String playlistName) {
        return By.xpath("//section[@id='playlists']//li/a[contains(text(),'" + playlistName + "')]");
}

public By playListNameFromAddTo(String playlistName) {
        return By.xpath("//section[@id='songResultsWrapper']//li[contains(text(),'" + playlistName + "')]");
}



public void createANewPlaylist() {

        findElement(createANewPlaylistPlusButton).click();
        findElement(createANewPlayListButton).click();
}
public void setPlaylistName(String newPlaylistName){
        findElement(playlistField).click();
        findElement(playlistField).sendKeys(Keys.chord(Keys.CONTROL,"A", Keys.BACK_SPACE));
        findElement(playlistField).sendKeys(newPlaylistName);
        findElement(playlistField).sendKeys(Keys.ENTER);
}

    public String getNotificationMsg(){
    return findElement(notificationMsg).getText();
}

public void choosePlayListFromAddTo(String playlistName) {
    findElement(playListNameFromAddTo(playlistName)).click();

}

public void choosePlayListFromSideBar(String playlistName) {
        findElement(playlistByNameFromSideBar(playlistName)).click();
}
public void contextClickPlayListFromSideBar(String playlistName) {
    actions.contextClick(findElement(playlistByNameFromSideBar(playlistName))).perform();
}

public void doubleClickPlaylistFromSideBar(String playlistName) {
    actions.doubleClick(findElement(playlistByNameFromSideBar(playlistName))).perform();

}

public void deletePlaylistByXButton(){
        findElement(deletePlaylistXBotton).click();
}

public void clickEditButton() {
    findElement(editButton).click();
}


public void setSearchFiled(String text){
    findElement(searchFiled).clear();
    findElement(searchFiled).sendKeys(text);
}

public void clickVewAllButton(){
    findElement(viewAllButton).click();
}

public void clickFirstSong(){
    findElement(firstSong).click();
}

public void clickAddToButton(){
    findElement(addToButton).click();
}

public void clickNextSongButton(){
        findElement(nextSongButton).click();
}

public void clickPlayResumeButton(){
        findElement(PlayResumeButton).click();
}

public WebElement isSongPlaying(){
        return findElement(soundBar);
}

public WebElement getUserAvatar(){
    return findElement(userAvatarIcon);
}


}

