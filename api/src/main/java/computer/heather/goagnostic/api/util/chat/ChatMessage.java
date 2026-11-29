package computer.heather.goagnostic.api.util.chat;

import computer.heather.goagnostic.api.util.player.Player;



//What can we do with chat messages, especially when newer versions have signing?
/**
 * A player-authored chat message received by a chat listener.
 */
public interface ChatMessage {
    

    /**
     * @return the player who sent this message.
     */
    public Player getSender();

    /**
     * @return the original unformatted text entered by the player, without their username or chat decoration.
     */
    public String getText();
 
    //THIS IS NOT CURRENTLY FUNCTIONAL OR RECCOMENDED
    //WARNING: On newer versions, this will lead to a message's signature being removed!
    //A workaround is to block the message and send a system message that visually looks the same.
    /**
     * NON-FUNCTIONAL! Do not use this method to edit chat messages.
     * Instead, block the original message and send a system message if a replacement is needed.
     * This avoids attempting to modify signed chat on newer versions.
     * @param in the replacement text.
     */
    public void setText(String in);

    //Simply stops the message from being sent.
    /**
     * Prevent the message from being sent. Only call this synchronously from within the chat listener.
     */
    public void blockMessage();


}
