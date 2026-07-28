
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务',
    enableValidate: true
})

@Injectable()
export class Modalcontainer2776dgmomglsympdwhBasicFormViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta',
        name: "{{modalcontainer_2776_dgmomglsympdwh_momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
        validRules: [
            {
                type: 'required',
                constraints: [true],
            }
        ]
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momDesignatedPeopleName_3b056837_q7hr',
        name: "{{modalcontainer_2776_dgmomglsympdwh_momDesignatedPeopleName_3b056837_q7hr}}",
        binding: 'momDesignatedPeopleName',
        updateOn: 'blur',
        defaultI18nValue: '指定人员名称',
    })
    momDesignatedPeopleName: FormControl;

    @NgFormControl({
        id: 'momTaskCode_4070cecb_0cmd',
        name: "{{modalcontainer_2776_dgmomglsympdwh_momTaskCode_4070cecb_0cmd}}",
        binding: 'momTaskCode',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
        validRules: [
            {
                type: 'matches',
                constraints: [''],
            }
        ]
    })
    momTaskCode: FormControl;

    @NgFormControl({
        id: 'momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432',
        name: "{{modalcontainer_2776_dgmomglsympdwh_momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

}