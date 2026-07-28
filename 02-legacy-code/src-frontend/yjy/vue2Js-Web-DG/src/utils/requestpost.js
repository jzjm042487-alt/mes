// 参数封装方法
//   sort    :[{ "sortField": "processSerialNumber","sortType": "Asc"}]          
export function $Axiosdata(e, sort) {
  let FilterConditions = [];
  if (e) {
    e.datalist.forEach((item) => {
      if (item.multiple && Array.isArray(item.value)) {
      const Filteritem = {
        FilterField: item.name, //字段名
        Compare: item.Compare, //默认0  需要模糊查询就传6
        Value: item.value, //参数值
        Relation: 1,
        Expresstype: 0,
      };
      item.value.forEach((v,i) => { 
        Filteritem.Value = v;
        const newFilteritem = {
          ...Filteritem,
          Value: v,
        };
        if (i === 0) {
          newFilteritem.Lbracket = "(";
        }
        if (i === item.value.length - 1) {
          newFilteritem.Rbracket = ")";
          newFilteritem.Compare = 5;
        }
        FilterConditions.push(newFilteritem);
      })
    } else {
      FilterConditions.push({
        FilterField: item.name, //字段名
        Compare: item.Compare, //默认0  需要模糊查询就传6
        Value: item.value, //参数值
        Relation: 1,
        Expresstype: 0,
      });
    }
    });
  }
  // relation":0   //如果是最后一个就加上这个
  if (FilterConditions.length > 0) {
    FilterConditions[FilterConditions.length - 1].relation = 0;
  }
  let datas = {
    entityFilter: {
      FilterConditions: FilterConditions,
      SortConditions: sort || [],
      IsUsePagination: e ? e.IsUsePagination : false, //是否需要分页
      Pagination: {
        PageIndex: e ? e.pageNumber : 0,
        PageSize: e ? e.pageSize : 0,
        PageCount: 0,
        TotalCount: 0,
      },
    },
  };
  return datas;
}
export default {
  $Axiosdata,
};
