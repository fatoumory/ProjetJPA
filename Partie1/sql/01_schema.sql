-- =====================================================
-- I-2) Insertion d'un nouveau film dans stock.film
-- film_id (AUTO_INCREMENT) et last_update (valeur par défaut)
-- sont remplis automatiquement par MySQL.
-- =====================================================

INSERT INTO stock.film (
    title,
    description,
    release_year,
    language_id,
    rental_duration,
    rental_rate,
    length,
    replacement_cost,
    rating,
    special_features
) VALUES (
    'MOSSANE',
    'Un film documentaire sur la vie d''une très belle fille sérère.',
    2026,
    1,
    5,
    3.99,
    120,
    20.99,
    'PG',
    'Trailers,Behind the Scenes'
);

-- Vérification
SELECT film_id, title, description, release_year, rating, special_features, last_update
FROM stock.film
WHERE title = 'MOSSANE';