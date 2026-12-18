-- =====================================================
-- I-1) Vérification de la restauration
-- =====================================================

SELECT table_schema, table_type, COUNT(*) AS nombre
FROM information_schema.tables
WHERE table_schema IN ('client', 'boutique', 'stock')
GROUP BY table_schema, table_type
ORDER BY table_schema, table_type;

SELECT 'stock.film' AS table_name, COUNT(*) AS lignes FROM stock.film
UNION ALL SELECT 'stock.actor', COUNT(*) FROM stock.actor
UNION ALL SELECT 'stock.inventory', COUNT(*) FROM stock.inventory
UNION ALL SELECT 'client.customer', COUNT(*) FROM client.customer
UNION ALL SELECT 'boutique.store', COUNT(*) FROM boutique.store
UNION ALL SELECT 'boutique.rental', COUNT(*) FROM boutique.rental
UNION ALL SELECT 'boutique.payment', COUNT(*) FROM boutique.payment;


-- =====================================================
-- I-3) Pourquoi MOSSANE est présent dans film_list et film_text
-- (à exécuter après 03_insertion_film.sql)
-- =====================================================

SET @f = (SELECT film_id FROM stock.film WHERE title = 'MOSSANE');

-- Le film est présent dans film_text et dans film_list
SELECT * FROM stock.film_text WHERE film_id = @f;
SELECT * FROM stock.film_list WHERE FID = @f;

-- film et film_text sont des tables, film_list est une vue
SELECT table_name, table_type
FROM information_schema.tables
WHERE table_schema = 'stock'
  AND table_name IN ('film', 'film_list', 'film_text');

-- Triggers qui alimentent film_text à partir de film
SHOW TRIGGERS FROM stock;

-- Requête enregistrée dans la vue film_list
SHOW CREATE VIEW stock.film_list;

-- La vue se met à jour automatiquement :
-- on rattache MOSSANE à une catégorie et à deux acteurs
INSERT INTO stock.film_category (film_id, category_id) VALUES (@f, 6);   -- 6 = Documentary
INSERT INTO stock.film_actor (actor_id, film_id) VALUES (1, @f), (2, @f);

SELECT * FROM stock.film_list WHERE FID = @f;