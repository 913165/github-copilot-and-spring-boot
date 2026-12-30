-- the trouble of the week, the worst first
SELECT id, email, status, attempts
FROM order_mail
WHERE status = 'FAILED'
   OR (status = 'WAITING' AND attempts > 1)
ORDER BY CASE WHEN status = 'FAILED' THEN 0 ELSE 1 END, attempts DESC, id;

-- put a repaired mail back into the tray
UPDATE order_mail
SET email = 'harry@example.com', status = 'WAITING', attempts = 0, next_try = CURRENT_TIMESTAMP
WHERE id = 1;
