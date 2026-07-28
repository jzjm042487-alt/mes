
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '烘焙计划模板',
    enableValidate: false
})

@Injectable()
export class Modalcontainer4546dgmomglhqyhbjhmblistLeftDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momWareHouseId_MomWareHouseId_MomWarehouseName_12c91cc2_ida8}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momTemplateName',
        name: "{{modalcontainer_4546_dgmomglhqyhbjhmblist_momTemplateName_0ff6fd5c_9rv5}}",
        binding: 'momTemplateName',
        updateOn: 'blur',
        defaultI18nValue: '模板名称',
    })
    momTemplateName: FormControl;

}