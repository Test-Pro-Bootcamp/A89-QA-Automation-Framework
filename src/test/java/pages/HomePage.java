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
By createANewPlaylistPlusButton=By.cssSelector("[class='fa fa-plus-circle create']");
By createANewPlayListButton=By.cssSelector("[data-testid='playlist-context-menu-create-simple']");
By createANewSmartPlaylistButton=By.cssSelector("[data-testid='playlist-context-menu-create-smart']");
By playlistField =By.cssSelector("[name='name']");
By notificationMsg=By.cssSelector("div.success.show");
By nextSongButton=By.xpath("//i[@data-testid='play-next-btn']");
By playResumeButton=By.xpath("//span[@data-testid='play-btn']");
By soundBar=By.xpath("//div[@data-testid='sound-bar-play']");
By deletePlaylistXButton=By.cssSelector("[title='Delete this playlist']");
By editButton=By.xpath("//*[@id='playlists']//nav/ul/li[1]");
By player=By.cssSelector("[class='album-thumb-wrapper']");


public By playlistByNameFromSideBar(String playlistName) {
        return By.xpath("//section[@id='playlists']//li/a[contains(text(),'" + playlistName + "')]");
}

public By playListNameFromAddTo(String playlistName) {
        return By.xpath("//section[@id='songResultsWrapper']//li[contains(text(),'" + playlistName + "')]");
}

public void plusButton() {
    click(createANewPlaylistPlusButton);
}
public void newPlaylistButton(){
        click(createANewPlayListButton);
}

public void setPlaylistName(String newPlaylistName) {
        WebElement playlistNameInput = findElement(playlistField);

        playlistNameInput.click();
        playlistNameInput.sendKeys(Keys.chord(Keys.CONTROL, "A"));
        playlistNameInput.sendKeys(newPlaylistName);
        playlistNameInput.sendKeys(Keys.ENTER);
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
    contextClick(playlistByNameFromSideBar(playlistName));
}

public void doubleClickPlaylistFromSideBar(String playlistName) {
    doubleClick(playlistByNameFromSideBar(playlistName));
}

public void deletePlaylistByXButton(){
        findElement(deletePlaylistXButton).click();
}

public void clickEditButton() {
    findElement(editButton).click();
}


public void setSearchFiled(String text){
    findElement(searchFiled).clear();
    findElement(searchFiled).sendKeys(text);
}

public void clickViewAllButton(){
    findElement(viewAllButton).click();
}

public void clickFirstSong(){
    findElement(firstSong).click();
}

public void clickAddToButton(){
    findElement(addToButton).click();
}

public void clickNextSongButton(){
    hoverPlay(player);
    findElement(nextSongButton).click();
}

public void clickPlayResumeButton(){
    hoverPlay(player);
    findElement(playResumeButton).click();
}

public WebElement getSoundBar(){
        return findElement(soundBar);
}

public WebElement getUserAvatar(){
    return findElement(userAvatarIcon);
}


}

