unit Forma_Principal;

interface

uses
  Winapi.Windows, Winapi.Messages, System.SysUtils, System.Variants, System.Classes, Vcl.Graphics,
  Vcl.Controls, Vcl.Forms, Vcl.Dialogs, Vcl.Imaging.pngimage, Vcl.ExtCtrls,
  Vcl.StdCtrls,  Vcl.Buttons, ShellAPI;

type
  TFormaPrincipal = class(TForm)
    Panel1: TPanel;
    Panel3: TPanel;
    Button1: TButton;
    Image1: TImage;
    Image2: TImage;
    Button2: TButton;
    BitBtn1: TBitBtn;
    BitBtn2: TBitBtn;
    BitBtn3: TBitBtn;
    BitBtn4: TBitBtn;
    BitBtn5: TBitBtn;
    procedure Button1Click(Sender: TObject);
    procedure Button2Click(Sender: TObject);
    procedure BitBtn1Click(Sender: TObject);
    procedure BitBtn3Click(Sender: TObject);
    procedure BitBtn2Click(Sender: TObject);
    procedure BitBtn5Click(Sender: TObject);
    procedure BitBtn4Click(Sender: TObject);
  private
    { Private declarations }
  public
    { Public declarations }
  end;

var
  FormaPrincipal: TFormaPrincipal;

implementation

{$R *.dfm}

uses Forma_LCD;

procedure TFormaPrincipal.BitBtn1Click(Sender: TObject);
begin
  try
         ShellExecute(FormaLCD.handle,nil,pChar('C:\Users\bobal\Desktop\automatas2\proyecto hibrido  multiplataforma\árbol expresión java\ArbolExpresiones.jar'),nil,nil,SW_SHOWNORMAL);
  except
        showMessage('No se ha encontrado la App');
  end;

end;

procedure TFormaPrincipal.BitBtn2Click(Sender: TObject);
begin
         try
         ShellExecute(FormaLCD.handle,nil,pChar('C:\Users\bobal\Desktop\automatas2\proyecto hibrido  multiplataforma\imágenes\horario.jpg'),nil,nil,SW_SHOWNORMAL);
  except
        showMessage('No se ha encontrado la imagen ');
  end;
end;

procedure TFormaPrincipal.BitBtn3Click(Sender: TObject);
begin

  try
           ShellExecute(FormaLCD.handle,nil,pChar('https://github.com/GermancitoDiaz/LosCariOsos'),nil,nil,SW_SHOWNORMAL);
  except
         showMessage('No abre el repo');
  end;
end;

procedure TFormaPrincipal.BitBtn4Click(Sender: TObject);
begin
    try
         ShellExecute(FormaLCD.handle,nil,pChar('https://drive.google.com/file/d/14gE6Yq7ZtjJtXLqnNCRHcbCMWs0C7S5p/view?usp=sharing'),nil,nil,SW_SHOWNORMAL);
  except
        showMessage('No se ha encontrado el debate ');
  end;
end;

procedure TFormaPrincipal.BitBtn5Click(Sender: TObject);
begin
     try
         ShellExecute(FormaLCD.handle,nil,pChar('C:\Users\bobal\Desktop\automatas2\proyecto hibrido  multiplataforma\archivos de texto\codigo_intermedio.txt'),nil,nil,SW_SHOWNORMAL);
  except
        showMessage('No se ha encontrado el archivo .txt ');
  end;
end;

procedure TFormaPrincipal.Button1Click(Sender: TObject);
begin
  Application.Terminate;
end;

procedure TFormaPrincipal.Button2Click(Sender: TObject);
begin
    FormaLCD.Show;
end;

end.
