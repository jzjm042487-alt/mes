
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '盘点任务',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        name: "{{momWareHouseId_MomWareHouseId_MomWarehouseName_caba66a1_wy6e}}",
        binding: 'momWareHouseId.momWareHouseId_MomWarehouseName',
        updateOn: 'blur',
        defaultI18nValue: '仓库名称',
    })
    momWareHouseId_MomWareHouseId_MomWarehouseName: FormControl;

    @NgFormControl({
        id: 'momWareProcess',
        name: "{{momWareProcess_8c3f8004_q5u6}}",
        binding: 'momWareProcess',
        updateOn: 'blur',
        defaultI18nValue: '盘点进度',
    })
    momWareProcess: FormControl;

    @NgFormControl({
        id: 'momTaskCode',
        name: "{{momTaskCode_50162d97_8211}}",
        binding: 'momTaskCode',
        updateOn: 'blur',
        defaultI18nValue: '任务编号',
    })
    momTaskCode: FormControl;

    @NgFormControl({
        id: 'momInventoryState',
        name: "{{momInventoryState_1dcc5060_a3a9}}",
        binding: 'momInventoryState',
        updateOn: 'change',
        defaultI18nValue: '盘点状态',
    })
    momInventoryState: FormControl;

    @NgFormControl({
        id: 'version',
        name: "{{version_bca1a93a_rju6}}",
        binding: 'version',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '时间',
    })
    version: FormControl;

    @NgFormControl({
        id: 'momDesignatedPeopleName',
        name: "{{momDesignatedPeopleName_45e5a717_x9th}}",
        binding: 'momDesignatedPeopleName',
        updateOn: 'blur',
        defaultI18nValue: '指定人员名称',
    })
    momDesignatedPeopleName: FormControl;

    @NgFormControl({
        id: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        name: "{{momReservoirArea_MomReservoirArea_MomReservoirAreaName_d9798571_8wbt}}",
        binding: 'momReservoirArea.momReservoirArea_MomReservoirAreaName',
        updateOn: 'blur',
        defaultI18nValue: '库区名称',
    })
    momReservoirArea_MomReservoirArea_MomReservoirAreaName: FormControl;

}