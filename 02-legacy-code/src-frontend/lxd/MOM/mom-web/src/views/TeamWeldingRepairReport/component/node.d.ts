declare class Node {
  id: number;
  text: string;
  checked: boolean;
  indeterminate: boolean;
  data: TreeNodeData;
  parent: Node;
  visible: boolean;
  isCurrent: boolean;
  store: TreeStore;
  isLeafByUser: boolean;
  isLeaf: boolean;
  canFocus: boolean;
  level: number;
  loaded: boolean;
  childNodes: Node[];
  loading: boolean;
  label: string;
}
export default Node;
