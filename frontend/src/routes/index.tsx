import { createFileRoute } from "@tanstack/react-router";
import { useEffect, useMemo, useState } from "react";
import { Plus, Building2, Tag, Trash2, Pencil, Filter, X } from "lucide-react";
import { Button } from "@/components/ui/button";
import {
  Dialog,
  DialogContent,
  DialogFooter,
  DialogHeader,
  DialogTitle,
  DialogTrigger,
} from "@/components/ui/dialog";
import { Input } from "@/components/ui/input";
import { Label } from "@/components/ui/label";
import {
  Select,
  SelectContent,
  SelectItem,
  SelectTrigger,
  SelectValue,
} from "@/components/ui/select";

type Item = { id: string; name: string; price: number; company: string };

const STORAGE_KEY = "items-list-v1";
const ALL = "__all__";

export const Route = createFileRoute("/")({
  head: () => ({
    meta: [
      { title: "Lista de Itens" },
      { name: "description", content: "Cadastre itens com nome, preço e empresa." },
    ],
  }),
  component: Index,
});

function Index() {
  const [items, setItems] = useState<Item[]>([]);
  const [open, setOpen] = useState(false);
  const [editingId, setEditingId] = useState<string | null>(null);
  const [name, setName] = useState("");
  const [price, setPrice] = useState("");
  const [company, setCompany] = useState("");
  const [filterCompany, setFilterCompany] = useState<string>(ALL);

  useEffect(() => {
    try {
      const raw = localStorage.getItem(STORAGE_KEY);
      if (raw) setItems(JSON.parse(raw));
    } catch {}
  }, []);

  useEffect(() => {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(items));
  }, [items]);

  const companies = useMemo(
    () => Array.from(new Set(items.map((i) => i.company))).sort(),
    [items],
  );

  const visibleItems = useMemo(
    () =>
      filterCompany === ALL
        ? items
        : items.filter((i) => i.company === filterCompany),
    [items, filterCompany],
  );

  const resetForm = () => {
    setEditingId(null);
    setName("");
    setPrice("");
    setCompany("");
  };

  const openCreate = () => {
    resetForm();
    setOpen(true);
  };

  const openEdit = (item: Item) => {
    setEditingId(item.id);
    setName(item.name);
    setPrice(String(item.price));
    setCompany(item.company);
    setOpen(true);
  };

  const submit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!name.trim() || !company.trim()) return;
    const parsed = parseFloat(price.replace(",", "."));
    const safePrice = Number.isFinite(parsed) ? parsed : 0;
    if (editingId) {
      setItems((prev) =>
        prev.map((i) =>
          i.id === editingId
            ? { ...i, name: name.trim(), price: safePrice, company: company.trim() }
            : i,
        ),
      );
    } else {
      setItems((prev) => [
        ...prev,
        {
          id: crypto.randomUUID(),
          name: name.trim(),
          price: safePrice,
          company: company.trim(),
        },
      ]);
    }
    resetForm();
    setOpen(false);
  };

  const removeItem = (id: string) =>
    setItems((prev) => prev.filter((i) => i.id !== id));

  const total = visibleItems.reduce((s, i) => s + i.price, 0);
  const fmt = (n: number) =>
    n.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });

  return (
    <div className="min-h-screen bg-background">
      <header className="border-b border-border">
        <div className="mx-auto max-w-3xl px-6 py-8">
          <h1 className="text-3xl font-semibold tracking-tight text-foreground">
            Lista de Itens
          </h1>
          <p className="mt-1 text-sm text-muted-foreground">
            {visibleItems.length}{" "}
            {visibleItems.length === 1 ? "item" : "itens"}
            {filterCompany !== ALL && ` · ${filterCompany}`} · {fmt(total)}
          </p>

          <div className="mt-5 flex items-center gap-2">
            <Filter className="h-4 w-4 text-muted-foreground" />
            <Select value={filterCompany} onValueChange={setFilterCompany}>
              <SelectTrigger className="w-[240px]">
                <SelectValue placeholder="Filtrar por empresa" />
              </SelectTrigger>
              <SelectContent>
                <SelectItem value={ALL}>Todas as empresas</SelectItem>
                {companies.map((c) => (
                  <SelectItem key={c} value={c}>
                    {c}
                  </SelectItem>
                ))}
              </SelectContent>
            </Select>
            {filterCompany !== ALL && (
              <Button
                variant="ghost"
                size="icon"
                onClick={() => setFilterCompany(ALL)}
                aria-label="Limpar filtro"
              >
                <X className="h-4 w-4" />
              </Button>
            )}
          </div>
        </div>
      </header>

      <main className="mx-auto max-w-3xl px-6 py-8 pb-32">
        {visibleItems.length === 0 ? (
          <div className="rounded-xl border border-dashed border-border p-16 text-center">
            <p className="text-sm text-muted-foreground">
              {items.length === 0
                ? "Nenhum item ainda. Toque no botão + para adicionar."
                : "Nenhum item para essa empresa."}
            </p>
          </div>
        ) : (
          <ul className="space-y-3">
            {visibleItems.map((item) => (
              <li
                key={item.id}
                className="group flex items-center justify-between rounded-xl border border-border bg-card p-4 shadow-sm transition hover:shadow-md"
              >
                <div className="min-w-0 flex-1">
                  <p className="truncate font-medium text-card-foreground">
                    {item.name}
                  </p>
                  <div className="mt-1 flex items-center gap-3 text-xs text-muted-foreground">
                    <span className="inline-flex items-center gap-1">
                      <Building2 className="h-3.5 w-3.5" />
                      {item.company}
                    </span>
                    <span className="inline-flex items-center gap-1">
                      <Tag className="h-3.5 w-3.5" />
                      {fmt(item.price)}
                    </span>
                  </div>
                </div>
                <div className="flex items-center gap-1 opacity-0 transition group-hover:opacity-100">
                  <Button
                    variant="ghost"
                    size="icon"
                    onClick={() => openEdit(item)}
                    aria-label="Editar item"
                  >
                    <Pencil className="h-4 w-4" />
                  </Button>
                  <Button
                    variant="ghost"
                    size="icon"
                    onClick={() => removeItem(item.id)}
                    aria-label="Remover item"
                  >
                    <Trash2 className="h-4 w-4" />
                  </Button>
                </div>
              </li>
            ))}
          </ul>
        )}
      </main>

      <Dialog
        open={open}
        onOpenChange={(v) => {
          setOpen(v);
          if (!v) resetForm();
        }}
      >
        <DialogTrigger asChild>
          <Button
            size="icon"
            onClick={openCreate}
            className="fixed bottom-8 right-8 h-14 w-14 rounded-full shadow-lg hover:shadow-xl"
            aria-label="Adicionar item"
          >
            <Plus className="h-6 w-6" />
          </Button>
        </DialogTrigger>
        <DialogContent>
          <DialogHeader>
            <DialogTitle>{editingId ? "Editar item" : "Novo item"}</DialogTitle>
          </DialogHeader>
          <form onSubmit={submit} className="space-y-4">
            <div className="space-y-2">
              <Label htmlFor="name">Nome</Label>
              <Input
                id="name"
                value={name}
                onChange={(e) => setName(e.target.value)}
                placeholder="Ex: Notebook"
                autoFocus
                required
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="price">Preço</Label>
              <Input
                id="price"
                type="number"
                inputMode="decimal"
                step="0.01"
                value={price}
                onChange={(e) => setPrice(e.target.value)}
                placeholder="0,00"
              />
            </div>
            <div className="space-y-2">
              <Label htmlFor="company">Empresa</Label>
              <Input
                id="company"
                value={company}
                onChange={(e) => setCompany(e.target.value)}
                placeholder="Ex: Acme Ltda"
                required
              />
            </div>
            <DialogFooter>
              <Button
                type="button"
                variant="ghost"
                onClick={() => {
                  setOpen(false);
                  resetForm();
                }}
              >
                Cancelar
              </Button>
              <Button type="submit">
                {editingId ? "Salvar" : "Adicionar"}
              </Button>
            </DialogFooter>
          </form>
        </DialogContent>
      </Dialog>
    </div>
  );
}
