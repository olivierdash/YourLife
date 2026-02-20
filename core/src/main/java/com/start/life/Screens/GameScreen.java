package com.start.life.Screens;

import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.ScreenUtils;
import com.start.life.Entity.Player;

public class GameScreen extends ScreenAdapter {
    private SpriteBatch batch;
    private Texture texture;
    private Player player;

    public GameScreen() {
        batch = new SpriteBatch();
        texture = new Texture("player.png"); // Assure-toi que le nom est correct

        // Optionnel : pour un pixel art bien net quand on l'agrandit
        texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        // int largeurFrame = 64;
        // int hauteurFrame = 64;

        // 1. Découpage automatique de toute la feuille
        TextureRegion[][] temp = TextureRegion.split(texture, 64, 64);
        // 2. On récupère les 4 premières images de la 1ère ligne (Animation Idle)
        // Animation Idle (Ligne 0, colonnes 0 à 3)
        TextureRegion[] idleFrames = new TextureRegion[4];
        for (int i = 0; i < 4; i++)
            idleFrames[i] = temp[0][i];

        // Animation Walk (Ligne 1, colonnes 0 à 7) - Il y a 8 frames de marche
        TextureRegion[] walkFrames = new TextureRegion[8];
        for (int i = 0; i < 8; i++)
            walkFrames[i] = temp[1][i];

        // Dans le constructeur de GameScreen, après idleFrames et walkFrames

        // Animation Run (Ligne 2)
        TextureRegion[] runFrames = new TextureRegion[8];
        for (int i = 0; i < 8; i++)
            runFrames[i] = temp[2][i];

        // Animation Jump (Ligne 3)
        TextureRegion[] jumpFrames = new TextureRegion[1]; // Souvent une seule image
        jumpFrames[0] = temp[3][0];

        // On envoie tout au Player
        player = new Player(idleFrames, walkFrames, runFrames, jumpFrames, 100, 100);

    }

    @Override
    public void render(float delta) {
        // Effacer l'écran
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        // Mettre à jour la logique (temps d'animation, déplacements)
        player.update(delta);

        // Dessiner
        batch.begin();
        player.draw(batch);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        texture.dispose();
    }
}