
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务明细',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2776dgmomglsympdwhDgmomglsympdmxUkrcComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6',
        name: "{{modalcontainer_2776_dgmomglsympdwh_momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName_f1b85f18_vqh6}}",
        binding: 'momInventoryDetailsId.momInventoryDetailsId_MomMaterialId_MomMaterialName',
        updateOn: 'blur',
        defaultI18nValue: '物料名称',
    })
    momInventoryDetailsId_MomInventoryDetailsId_MomMaterialId_MomMaterialName: FormControl;

}