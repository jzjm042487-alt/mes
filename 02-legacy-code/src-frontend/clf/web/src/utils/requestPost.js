// 参数封装方法
export function $axiosdata(e) {
  let FilterConditions=[]
  if(e){
    e.datalist.forEach(item=>{
      if(item.Lbracket){
        FilterConditions.push({
                  "FilterField": item.name,   //字段名
                  "Compare": item.Compare,   //默认0  需要模糊查询就传6
                  "Value": item.value,   //参数值
                  "Relation": item.Relation||1,
                  'Lbracket':item.Lbracket,
                  "Expresstype": 0,
                  'relation':item.relation
              })
      }else if(item.Rbracket){
        FilterConditions.push({
                  "FilterField": item.name,   //字段名
                  "Compare": item.Compare,   //默认0  需要模糊查询就传6
                  "Value": item.value,   //参数值
                  "Relation": item.Relation||1,
                  'Rbracket':item.Rbracket,
                  "Expresstype": 0,
                  'relation':item.relation
              })
      }else{
        FilterConditions.push({
                  "FilterField": item.name,   //字段名
                  "Compare": item.Compare,   //默认0  需要模糊查询就传6
                  "Value": item.value,   //参数值
                 "Relation": item.Relation||1,
                  "Expresstype": 0,
                  // 'relation':item.relation||''
              })
      }
     
    })
  }
  // relation":0   //如果是最后一个就加上这个
  if(FilterConditions.length>0){
    FilterConditions[FilterConditions.length-1].relation=0
  }
  let datas={
      "entityFilter": {
          "FilterConditions": FilterConditions,
          "SortConditions": e?e.SortConditions:[],
          "IsUsePagination": e?e.IsUsePagination:false,   //是否需要分页
          "Pagination": {
              "PageIndex": e?e.pageNumber:0,
              "PageSize": e?e.pageSize:0,
              "PageCount": 0,
              "TotalCount": 0
          }
      }
  }
  return datas
  }
  export default {
    $axiosdata
  }
  