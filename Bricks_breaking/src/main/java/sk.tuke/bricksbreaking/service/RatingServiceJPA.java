package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Rating;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;
import java.util.Date;

@Transactional
public class RatingServiceJPA implements RatingService{
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public void setRating(Rating rating) {
        Rating existingRating = getRatingEntity(rating.getGame(), rating.getPlayer());
        if (existingRating != null) {
            existingRating.setRating(rating.getRating());
            existingRating.setRatedOn(new Date());
            entityManager.merge(existingRating);
        } else {
            entityManager.persist(rating);
        }
    }

    @Override
    public int getAverageRating(String game) {
        TypedQuery<Double> query = entityManager.createQuery(
                "SELECT AVG(r.rating) FROM Rating r WHERE r.game = :game", Double.class);
        query.setParameter("game", game);
        Double average = query.getSingleResult();
        return average != null ? average.intValue() : 0;
    }


    @Override
    public int getRating(String game, String player) {
        Rating rating = getRatingEntity(game, player);
        return rating != null ? rating.getRating() : 0;
    }

    @Override
    public void reset() {
        entityManager.createNativeQuery("DELETE FROM rating").executeUpdate();
    }

    private Rating getRatingEntity(String game, String player) {
        TypedQuery<Rating> query = entityManager.createQuery(
                "SELECT r FROM Rating r WHERE r.game = :game AND r.player = :player", Rating.class);
        query.setParameter("game", game);
        query.setParameter("player", player);
        return query.getResultStream().findFirst().orElse(null);
    }
}
