unit Forma_Principal;

interface

uses
  Winapi.Windows, Winapi.Messages, System.SysUtils, System.Variants, System.Classes, Vcl.Graphics,
  Vcl.Controls, Vcl.Forms, Vcl.Dialogs, Vcl.Imaging.pngimage, Vcl.ExtCtrls,
  Vcl.StdCtrls;

type
  TFormaPrincipal = class(TForm)
    Panel1: TPanel;
    Panel3: TPanel;
    Button1: TButton;
    Image1: TImage;
    Image2: TImage;
    Button2: TButton;
    Button3: TButton;
    Button4: TButton;
    procedure Button1Click(Sender: TObject);
    procedure Button2Click(Sender: TObject);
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

procedure TFormaPrincipal.Button1Click(Sender: TObject);
begin
  Application.Terminate;
end;

procedure TFormaPrincipal.Button2Click(Sender: TObject);
begin
    FormaLCD.Show;
end;

end.
