package model;
import jakarta.persistence.*;

@Entity
@Table(name = "gameplatforms")
public class GamePlatform {

    @EmbeddedId
    private GamePlatformId id = new GamePlatformId();

    @ManyToOne
    @MapsId("gameId")
    @JoinColumn(name = "game_id")
    private Game game;

    @ManyToOne
    @MapsId("platformId")
    @JoinColumn(name = "platform_id")
    private Platform platform;

    public GamePlatform() {}

    public GamePlatform(Game game, Platform platform) {
        this.game = game;
        this.platform = platform;
        // Sincronizamos la clave compuesta
        this.id = new GamePlatformId(game.getId(), platform.getId());
    }

    public GamePlatformId getId() {
        return id;
    }
    public void setId(GamePlatformId id) {
        this.id = id;
    }

    public Game getGame() {
        return game;
    }
    public void setGame(Game game) {
        this.game = game;
    }

    public Platform getPlatform() {
        return platform;
    }
    public void setPlatform(Platform platform) {
        this.platform = platform;
    }
}