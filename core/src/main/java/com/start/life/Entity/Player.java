package com.start.life.Entity;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Player extends CaracteristiquesEntites {
    private Animation<TextureRegion> animationIdle;
    private Animation<TextureRegion> animationWalk;

    public enum State {
        IDLE, WALKING, RUNNING, JUMPING
    }

    private State currentState = State.IDLE;

    private Animation<TextureRegion> animIdle, animWalk, animRun, animJump;
    private float stateTime;
    private float echelle = 4f;
    private boolean isMoving; // Pour savoir quelle animation jouer
    private boolean faceADroite = true; // Pour le flip de l'image

    // Le constructeur reçoit maintenant DEUX tableaux de frames
    public Player(TextureRegion[] idle, TextureRegion[] walk, TextureRegion[] run, TextureRegion[] jump, float x,
            float y) {
        super(idle[0].getTexture(), x, y);
        this.animIdle = new Animation<>(0.15f, idle);
        this.animWalk = new Animation<>(0.1f, walk);
        this.animRun = new Animation<>(0.08f, run); // Plus rapide
        this.animJump = new Animation<>(0.1f, jump);
    }

    @Override
    public void update(float delta) {
        stateTime += delta;

        // 1. On détermine la vitesse et l'état de base
        boolean shiftPresse = Gdx.input.isKeyPressed(Keys.SHIFT_LEFT) || Gdx.input.isKeyPressed(Keys.SHIFT_RIGHT);
        float vitesseActuelle = shiftPresse ? 450f : 250f; // Plus rapide si on court

        boolean aBouge = false;

        // 2. Gestion des déplacements (ZQSD / Flèches)
        if (Gdx.input.isKeyPressed(Keys.Z) || Gdx.input.isKeyPressed(Keys.UP)) {
            getPosition().y += vitesseActuelle * delta;
            aBouge = true;
        }
        if (Gdx.input.isKeyPressed(Keys.S) || Gdx.input.isKeyPressed(Keys.DOWN)) {
            getPosition().y -= vitesseActuelle * delta;
            aBouge = true;
        }
        if (Gdx.input.isKeyPressed(Keys.Q) || Gdx.input.isKeyPressed(Keys.LEFT)) {
            getPosition().x -= vitesseActuelle * delta;
            aBouge = true;
            faceADroite = false;
        }
        if (Gdx.input.isKeyPressed(Keys.D) || Gdx.input.isKeyPressed(Keys.RIGHT)) {
            getPosition().x += vitesseActuelle * delta;
            aBouge = true;
            faceADroite = true;
        }

        // 3. Détermination de l'état (Machine à états)
        if (Gdx.input.isKeyPressed(Keys.SPACE)) {
            currentState = State.JUMPING;
        } else if (aBouge) {
            if (shiftPresse) {
                currentState = State.RUNNING;
            } else {
                currentState = State.WALKING;
            }
        } else {
            currentState = State.IDLE;
        }

        // 4. On garde le joueur dans l'écran
        empecherSortieEcran();
    }

    private void empecherSortieEcran() {
        float largeurReelle = 64 * echelle;
        float hauteurReelle = 64 * echelle;

        if (getPosition().x < 0)
            getPosition().x = 0;
        if (getPosition().y < 0)
            getPosition().y = 0;

        if (getPosition().x > Gdx.graphics.getWidth() - largeurReelle) {
            getPosition().x = Gdx.graphics.getWidth() - largeurReelle;
        }
        if (getPosition().y > Gdx.graphics.getHeight() - hauteurReelle) {
            getPosition().y = Gdx.graphics.getHeight() - hauteurReelle;
        }
    }

    @Override
    public void draw(SpriteBatch batch) {
        TextureRegion currentFrame; // On l'appelle currentFrame ici

        // 1. On choisit la bonne animation selon l'état
        switch (currentState) {
            case WALKING:
                currentFrame = animWalk.getKeyFrame(stateTime, true);
                break;
            case RUNNING:
                currentFrame = animRun.getKeyFrame(stateTime, true);
                break;
            case JUMPING:
                currentFrame = animJump.getKeyFrame(stateTime, true);
                break;
            default:
                currentFrame = animIdle.getKeyFrame(stateTime, true);
                break;
        }

        // 2. On prépare les dimensions
        float largeur = currentFrame.getRegionWidth() * echelle;
        float hauteur = currentFrame.getRegionHeight() * echelle;

        // 3. On dessine avec le système de direction (flip horizontal manuel)
        if (faceADroite) {
            // Dessin normal vers la droite
            batch.draw(currentFrame, getPosition().x, getPosition().y, largeur, hauteur);
        } else {
            // Dessin vers la gauche : on décale X de la largeur et on met une largeur
            // négative
            batch.draw(currentFrame, getPosition().x + largeur, getPosition().y, -largeur, hauteur);
        }
    }
}