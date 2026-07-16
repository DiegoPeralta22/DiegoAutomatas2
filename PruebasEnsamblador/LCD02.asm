;Peralta Perez Luis Diego  -PRUEBA LCD 
.model small
.stack
.data
       MENsAJE DB 'HOLA MUNDO LCD'  ;LONG 
.code 

    mov ax,@data
    mov ds,ax
    mov es,ax       
                
                
    
    
    MOV sI,0 ;INICE 
    mov cx,14 
     MOV DX,2040H ;NUMERO PUERTO INICIAL DEL LCD 
    
    label01: 
    MOV AL,MENsAJE[sI]
    OUT DX,AL   ;ENVIAR HACIA EL PUERTO EL CONTENIDO DEL <AL>
    inc sI
    inc dx
    loop label01
    
                
    MOV AX,4C00H
    INT 21H
    
end  