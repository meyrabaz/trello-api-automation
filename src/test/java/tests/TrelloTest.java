package tests;

import base.BaseTest;
import model.BoardCreateRequest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BoardService;
import pages.CardService;

public class TrelloTest extends BaseTest {

    @Test
    public void trelloScenario() {

        BoardService boardService = new BoardService();
        CardService cardService = new CardService();

        BoardCreateRequest request =
                new BoardCreateRequest("API Automation Board")
                        .setDesc("Created via Rest Assured");

        String boardId = boardService.createBoard(request);
        Assert.assertNotNull(boardId, "Board ID should not be null after creation");

        String listId = boardService.getFirstListId(boardId);
        Assert.assertNotNull(listId, "List ID should not be null");

        String card1 = cardService.createCard(listId, "First Card");
        Assert.assertNotNull(card1, "First card ID should not be null");
        String card2 = cardService.createCard(listId, "Second Card");
        Assert.assertNotNull(card2, "Second card ID should not be null");

        String randomCard = Math.random() < 0.5 ? card1 : card2;
        cardService.updateCard(randomCard, "Updated Card");

        cardService.deleteCard(card1);
        cardService.deleteCard(card2);

        boardService.deleteBoard(boardId);
    }
}
