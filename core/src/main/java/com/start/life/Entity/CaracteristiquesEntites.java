package com.start.life.Entity;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;

public abstract class CaracteristiquesEntites implements GameObject{
    private Vector2 position;
    private Texture texture;
    public CaracteristiquesEntites(Texture texture, float x, float y) {
        this.texture = texture;
        this.position = new Vector2(x, y);
    }

    @Override
    public void draw(SpriteBatch batch){
        batch.draw(getTexture(), getPosition().x, getPosition().y);
    }

    public Vector2 getPosition() {
        return position;
    }
    public void setPosition(Vector2 position) {
        this.position = position;
    }
    public Texture getTexture() {
        return texture;
    }
    public void setTexture(Texture texture) {
        this.texture = texture;
    }
}
