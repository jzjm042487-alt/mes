type positionType = 'left' | 'right' | 'top' | 'bottom';
export default {
  /* 为元素添加拖拽功能,使用时另一个兄弟div最好添加fx-fill类名，以实现自动铺满 */
  mounted:(el: HTMLElement, binding: { value: positionType | positionType[] /* 要添加的拖拽线的位置 */ }) => {
    el.style.position = 'relative';
    let pArr: positionType[] = [];
    const pStr: Record<positionType, string> = {
      "left": "width:6px; height:100%; top:0; left:0; cursor: e-resize;",
      "right": "width:6px; height:100%; top:0; right:0; cursor: e-resize;",
      "top": "height:6px; width:100%; top:0; left:0; cursor: ns-resize;",
      "bottom": "height:6px; width:100%; bottom:0; left:0; cursor: ns-resize;border-bottom: 1px var(--el-border-color) var(--el-border-style);",
    };
    if (typeof binding.value === 'string') {
      pArr = [binding.value];
    } else {
      pArr = binding.value;
    }
    pArr.forEach((item: positionType) => {
      const lineDom = document.createElement('div'); // 拖拽线
      lineDom.setAttribute('style', ` background: var(--igix-hover);  position: absolute;  margin: auto; z-index: 1; font-size: 10px;user-select:none; ${pStr[item]}`);
      lineDom.addEventListener('mousedown', (e) => {
        let startY = e.clientY; // 鼠标按下时，元素el距离offsetTop的距离
        let startX = e.clientX; 
        let startHeight = el.offsetHeight;
        let startWidth = el.offsetWidth;
        document.onmousemove = function (e) {
          e.preventDefault();
          if (item === 'left' || item === 'right') {
            const xl = e.clientX - startX; // 鼠标移动的距离
            el.style.width = `${startWidth + Number(item === 'left') * xl}px`;
          } else if (item === 'top' || item === 'bottom') { 
            const yl = e.clientY - startY; // 鼠标移动的距离
            el.style.height = `${startHeight + Math.pow(-1, Number(item === 'top')) * yl}px`;
          }
          lineDom.innerText = `${el.style.height}`;
        };
        document.onmouseup = function (e) {
          startY = e.clientY - el.offsetTop; // 鼠标按下时，元素el距离顶部的距离
          startX = e.clientX - el.offsetLeft; 
          startHeight = el.offsetHeight;
          startWidth = el.offsetWidth;
          lineDom.innerText = "";
          document.onmousemove = null;
          document.onmouseup = null;
        }
      }, false);
      el.appendChild(lineDom);
    })

  }
}