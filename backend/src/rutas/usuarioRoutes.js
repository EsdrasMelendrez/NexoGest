const router=require('express').Router();
router.post('/',require('../controlador/usuarioController').login);
module.exports=router;
