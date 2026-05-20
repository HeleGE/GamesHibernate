package model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class GamePlatformId implements Serializable {

    @Column(name = "game_id")
    private Integer gameId;

    @Column(name = "platform_id")
    private Integer platformId;

    public GamePlatformId() {}

    public GamePlatformId(Integer gameId, Integer platformId) {
        this.gameId = gameId;
        this.platformId = platformId;
    }

    public Integer getGameId() {
        return gameId;
    }
    public void setGameId(Integer gameId) {
        this.gameId = gameId;
    }

    public Integer getPlatformId() {
        return platformId;
    }
    public void setPlatformId(Integer platformId) {
        this.platformId = platformId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GamePlatformId that = (GamePlatformId) o;
        return Objects.equals(gameId, that.gameId) &&
                Objects.equals(platformId, that.platformId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(gameId, platformId);
    }
}
